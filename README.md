# Kotlin Tutorial

> 🌐 웹에서 바로 보기 (GitHub Pages): https://92hoy.github.io/kotlin_tutorial/  
> 🛡️ Cloudflare Worker (WAF + Rate Limiting 적용): https://kotlin-tutorial.hoy9209.workers.dev

Java로만 안드로이드 앱을 만들어 오다가, Kotlin 핵심 문법을 직접 만져 보면서 익히려고 만든 Jetpack Compose 실습 앱임.
처음에는 기능을 많이 넣었다가, 실무에서 가장 자주 쓰는 **7가지 핵심 문법**과 **Java 비교**에 집중하도록 줄였음.

> ✨ 이 프로젝트는 AI 도구(Claude, Gemini)를 활용해 기획하고 구현했음. 앱 푸터와 웹 상단·푸터에도 같은 내용을 표시함.

## 앱 화면 구성
하단 탭 3개로 나뉨.

| 탭 | 내용 |
|---|---|
| 실습 | 초급·중급·고급 필터 + 7개 실습 카드. 카드를 누르면 바로 실습 화면으로 들어감 |
| 단계 비교 | 초급·중급·고급이 각각 Java의 어떤 불편함을 해결하는지 비교 |
| Java→Kt | Null 체크, 모델, 유틸, 스코프 함수, 비동기를 Java 코드와 한 줄씩 비교 |

실습 화면에서는 값을 바꾸거나 버튼을 눌러 결과를 바로 확인하고, 상단과 항목 옆의 **Java 비교** 버튼으로 같은 동작의 Java 코드를 팝오버로 볼 수 있음.
라이트·다크 테마 전환 지원.

## 다루는 7가지

| 단계 | 항목 | 키워드 |
|---|---|---|
| 초급 | Null 안전성 | `String?`, `?.`, `?:`, `?.let`, `!!` |
| 초급 | Data Class | `data class`, `copy()`, 구조 분해, `==` vs `===` |
| 중급 | 컬렉션 연산 | `filter`, `map`, `groupBy` |
| 중급 | 확장 함수 | `String.isEmail()`, `Int.toWon()`, `String?.orDash()`, 확장 프로퍼티 |
| 중급 | 스코프 함수 | `let`, `apply`, `run`, `also`, `with` |
| 고급 | Sealed 상태 & when | `sealed interface`, `data object`, 스마트 캐스트 |
| 고급 | 코루틴 기초 | `suspend`, `launch`, `async / await`, `Job.cancel()` |

## 웹 버전 (`docs/index.html`)
설치 없이 볼 수 있게 같은 내용을 HTML 한 파일로 만들어 GitHub Pages로 올렸음.

- **실습실**: 7개 주제를 직접 조작하고, 오른쪽에서 Kotlin과 Java 코드를 나란히 비교
- **성능 차트**: Java와 Kotlin의 구조 차이(스레드와 코루틴, 모델 코드 양, inline)를 막대로 비교하고, 순차 호출과 병렬 호출 로딩 시뮬레이터 제공
  - 막대와 시뮬레이터 값은 개념 설명용 **예시 값**이고 실제 측정 결과가 아님
  - 시뮬레이터는 Java `CompletableFuture` 병렬과 Kotlin `async` 병렬을 같은 조건으로 비교함. 병렬로 하면 시간은 같고, 차이는 코드 작성 방식에 있음
- **코틀린 놀이터**: Java 코드를 Kotlin 한 줄로 바꾸는 챌린지, null이 섞인 객체 체인에서 Java와 Kotlin 결과를 비교하는 NPE 레이스

## Cloudflare Worker (`worker/`)
웹 버전을 Cloudflare Worker로 서빙할 때 쓰는 설정임.

- WAF 규칙 5개: 허용 메서드 제한, 민감 경로(`.env`, `.git`, `wp-admin` 등) 차단, 스캐너 User-Agent 차단, SQLi·XSS·경로 탐색 패턴 차단, 비정상 URL 길이·빈 User-Agent 차단
- Rate Limiting 1개: IP당 10초에 30회 (IP는 Cloudflare가 넣어 주는 `cf-connecting-ip` 기준)
- 보안 헤더(CSP, X-Frame-Options 등) 추가, `/health`로 상태 확인

## 디렉토리 구조
```
app/src/main/java/com/example/kotlintutorial
├─ MainActivity.kt        진입점 (Edge-to-Edge, 라이트/다크 전환)
└─ ui/
   ├─ theme/              색상, 타이포그래피, 테마
   ├─ components/         상단 헤더·하단 탭·푸터, 실습 공통 틀, Java 비교 팝오버, 코드 블록
   ├─ model/              SkillLevel(초·중·고급), Lesson, 7개 실습 목록
   ├─ home/               실습 홈, 단계 비교, Java→Kt 화면
   ├─ navigation/         메인(3탭) → 실습 화면 이동
   └─ practice/           7개 실습 화면, 확장 함수 모음
app/src/test/.../practice  확장 함수, null 안전성 단위 테스트
docs/index.html            웹 버전 (GitHub Pages)
worker/                    Cloudflare Worker (WAF, Rate Limiting)
```

## 사용한 기술
- Kotlin 2.0, Jetpack Compose (Material 3), Navigation Compose
- Coroutines (`rememberCoroutineScope`, `async`, 취소)
- JUnit 4 단위 테스트, GitHub Actions (빌드 + 단위 테스트)
- 웹: HTML, CSS, JavaScript (프레임워크 없이 한 파일)
- Cloudflare Workers

## 실행 방법
1. Android Studio 최신 안정 버전으로 이 저장소를 연다.
2. Gradle Sync 후 에뮬레이터나 실기기(Android 8.0 이상)에서 `app`을 실행한다.
3. 터미널에서는 아래 명령으로 빌드와 테스트를 돌린다.
   ```bash
   gradle :app:assembleDebug
   gradle :app:testDebugUnitTest
   ```
4. 웹 버전은 `docs/index.html`을 브라우저로 열면 됨.

## 새 실습 추가하는 법
1. `ui/practice/`에 `PracticeScaffold`로 실습 화면을 만든다.
2. `ui/model/Lessons.kt`의 `coreLessons`에 `Lesson`을 하나 등록한다.
3. 홈 카드, 단계 필터, 화면 이동은 자동으로 반영됨.

## Java와 비교해서 느낀 점
- 모델 클래스가 `data class` 한 줄로 끝남. getter, setter, equals를 직접 쓸 필요 없음.
- null 체크가 `?.`, `?:`, `let`으로 짧아지고, 빠뜨리면 컴파일러가 알려 줌.
- 유틸 클래스 대신 확장 함수로 `price.toWon()`처럼 자연스럽게 호출할 수 있음.
- 콜백 대신 `suspend`로 비동기 코드를 위에서 아래로 읽히게 쓸 수 있음.
- 실행 속도 자체는 같은 JVM 바이트코드라 Java와 거의 같음. 차이는 코드 양과 안전성에서 남.

## 진행 상황
[ROADMAP.md](ROADMAP.md) 참고.
