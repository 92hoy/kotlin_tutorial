/**
 * 5가지 WAF 규칙 + 1가지 Rate Limiting 규칙을 적용하는 Cloudflare Worker.
 * - 정상 브라우저 요청(GET/HEAD)은 통과해 Kotlin Tutorial 웹 앱을 엣지 캐시와 함께 서빙합니다.
 * - 공격 패턴·스캐너·민감 경로 탐색·과도한 요청은 403 / 429로 즉시 차단합니다.
 */

const ORIGIN_HTML_URL =
  "https://raw.githubusercontent.com/92hoy/kotlin_tutorial/main/docs/index.html";

const ALLOWED_METHODS = new Set(["GET", "HEAD"]);

const SENSITIVE_PATH_PATTERNS = [
  /\/\.env/i,
  /\/\.git/i,
  /\/wp-admin/i,
  /\/wp-login/i,
  /\/xmlrpc\.php/i,
  /\/phpmyadmin/i,
  /\/admin\.php/i,
  /\/\.htaccess/i,
];

const BAD_BOT_UA_PATTERN =
  /(sqlmap|nikto|nmap|masscan|zgrab|dirbuster|gobuster|wpscan|acunetix|nessus|nuclei|hydra)/i;

const ATTACK_PAYLOAD_PATTERN =
  /(\.\.\/|\.\.%2f|<script|%3cscript|union\s+select|union%20select|sleep\(\d+\)|benchmark\(|\/etc\/passwd|cmd\.exe)/i;

const MAX_URL_LENGTH = 2048;

const SECURITY_HEADERS = {
  "X-Content-Type-Options": "nosniff",
  "X-Frame-Options": "DENY",
  "Referrer-Policy": "strict-origin-when-cross-origin",
  "Permissions-Policy": "camera=(), microphone=(), geolocation=()",
  "Content-Security-Policy":
    "default-src 'self'; script-src 'self' 'unsafe-inline'; style-src 'self' 'unsafe-inline' https://fonts.googleapis.com; font-src 'self' https://fonts.gstatic.com; img-src 'self' data:; connect-src 'self'; frame-ancestors 'none'; base-uri 'self'",
};

// 인메모리 폴백 (로컬 테스트 또는 바인딩 미지원 환경용)
const fallbackHits = new Map();

function checkFallbackRateLimit(ip, limit = 30, windowMs = 10_000) {
  const now = Date.now();
  const entry = fallbackHits.get(ip);
  if (!entry || now > entry.resetAt) {
    fallbackHits.set(ip, { count: 1, resetAt: now + windowMs });
    return true;
  }
  entry.count += 1;
  return entry.count <= limit;
}

function evaluateWafRules(request, url) {
  const ua = request.headers.get("user-agent") || "";
  const rawTarget = `${url.pathname}${url.search}`;
  let decodedTarget = rawTarget;
  try {
    decodedTarget = decodeURIComponent(rawTarget);
  } catch {
    // 잘못된 퍼센트 인코딩은 원문 그대로 검사
  }

  // Rule 1: 허용 메서드 제한 (GET, HEAD만 허용)
  if (!ALLOWED_METHODS.has(request.method)) {
    return { rule: "WAF-1", reason: "Method not allowed" };
  }

  // Rule 2: 민감 경로 스캔 차단
  if (SENSITIVE_PATH_PATTERNS.some((re) => re.test(decodedTarget))) {
    return { rule: "WAF-2", reason: "Sensitive path blocked" };
  }

  // Rule 3: 악성 보안 스캐너 User-Agent 차단
  if (BAD_BOT_UA_PATTERN.test(ua)) {
    return { rule: "WAF-3", reason: "Malicious scanner user-agent blocked" };
  }

  // Rule 4: SQLi / XSS / 경로 탐색 패턴 차단
  if (ATTACK_PAYLOAD_PATTERN.test(rawTarget) || ATTACK_PAYLOAD_PATTERN.test(decodedTarget)) {
    return { rule: "WAF-4", reason: "Suspicious payload pattern blocked" };
  }

  // Rule 5: 비정상 URL 길이 또는 빈 User-Agent 차단
  if (request.url.length > MAX_URL_LENGTH || ua.trim().length === 0) {
    return { rule: "WAF-5", reason: "Invalid URL length or empty user-agent" };
  }

  return null;
}

function jsonResponse(body, status, extraHeaders = {}) {
  return new Response(JSON.stringify(body), {
    status,
    headers: {
      "Content-Type": "application/json; charset=utf-8",
      ...SECURITY_HEADERS,
      ...extraHeaders,
    },
  });
}

export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    // x-forwarded-for는 클라이언트가 임의로 넣을 수 있어서 Rate Limiting 키로 쓰지 않음.
    // Cloudflare가 직접 넣어 주는 cf-connecting-ip만 신뢰한다.
    const clientIp = request.headers.get("cf-connecting-ip") || "unknown";

    // 1) WAF 5개 규칙 검사
    const wafBlock = evaluateWafRules(request, url);
    if (wafBlock) {
      console.log(JSON.stringify({ event: "waf_block", ip: clientIp, path: url.pathname, ...wafBlock }));
      return jsonResponse({ error: "Forbidden", ...wafBlock }, 403, {
        "X-WAF-Rule": wafBlock.rule,
      });
    }

    // 2) Rate Limiting 1개 규칙 검사 (IP당 10초 내 30회 제한)
    let allowed = true;
    if (env?.RATE_LIMITER && typeof env.RATE_LIMITER.limit === "function") {
      const outcome = await env.RATE_LIMITER.limit({ key: clientIp });
      allowed = outcome.success;
    } else {
      allowed = checkFallbackRateLimit(clientIp, 30, 10_000);
    }

    if (!allowed) {
      console.log(JSON.stringify({ event: "rate_limit_block", ip: clientIp, path: url.pathname }));
      return jsonResponse(
        { error: "Too Many Requests", rule: "RATE-LIMIT-1", limit: "30 req / 10s" },
        429,
        { "Retry-After": "10", "X-RateLimit-Rule": "RATE-LIMIT-1" },
      );
    }

    // 상태 및 보안 규칙 확인용 엔드포인트
    if (url.pathname === "/health") {
      return jsonResponse(
        {
          ok: true,
          service: "kotlin-tutorial",
          wafRules: 5,
          rateLimit: "30 requests / 10s per IP",
        },
        200,
      );
    }

    // 메인 웹 앱 엣지 캐시 서빙
    const upstream = await fetch(ORIGIN_HTML_URL, {
      cf: { cacheTtl: 300, cacheEverything: true },
    });

    if (!upstream.ok) {
      return jsonResponse({ error: "Upstream unavailable" }, 502);
    }

    const html = await upstream.text();
    return new Response(request.method === "HEAD" ? null : html, {
      status: 200,
      headers: {
        "Content-Type": "text/html; charset=utf-8",
        "Cache-Control": "public, max-age=300",
        "X-WAF-Status": "active(5-rules)",
        "X-RateLimit-Policy": "30;w=10",
        ...SECURITY_HEADERS,
      },
    });
  },
};
