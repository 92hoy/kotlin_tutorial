package com.example.kotlintutorial.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.CodeLanguage
import com.example.kotlintutorial.ui.components.CodeSnippet
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.components.PracticeCard
import com.example.kotlintutorial.ui.components.PracticeScaffold
import com.example.kotlintutorial.ui.components.ResultRow

/**
 * 스코프 함수 다섯 가지와 각각의 특징(객체 참조 방식, 반환값, 예시 코드)을 묶은 목록.
 *
 * Kotlin 포인트: enum도 생성자 프로퍼티를 가질 수 있어서 설명 데이터를 한곳에 모을 수 있다.
 */
private enum class ScopeKind(
    val fnName: String,
    val receiver: String,
    val returnValue: String,
    val bestUse: String,
    val tip: JavaCompareTip,
) {
    LET(
        fnName = "let",
        receiver = "it",
        returnValue = "람다 결과",
        bestUse = "null이 아닐 때 값 변환",
        tip = JavaCompareTip(
            title = "let vs if (x != null) 변환",
            diffSummary = "객체를 it으로 받아 다른 값으로 변환해 반환합니다. ?.let과 함께 null 안전 처리에 가장 많이 씁니다.",
            kotlinCode = """val upper = text?.let { it.trim().uppercase() }""",
            javaCode = """
                String upper = null;
                if (text != null) { upper = text.trim().toUpperCase(); }
            """,
        ),
    ),
    APPLY(
        fnName = "apply",
        receiver = "this",
        returnValue = "객체 자신",
        bestUse = "객체 생성·초기화 (Android Intent/View 설정)",
        tip = JavaCompareTip(
            title = "apply vs Java Intent/객체 setter 나열",
            diffSummary = "안드로이드에서 Intent나 View 속성을 설정할 때 변수명을 반복하지 않고 깔끔하게 초기화합니다.",
            kotlinCode = """
                val intent = Intent(ctx, DetailActivity::class.java).apply {
                    putExtra("id", 42)
                    addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
                }
            """,
            javaCode = """
                Intent intent = new Intent(ctx, DetailActivity.class);
                intent.putExtra("id", 42);
                intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            """,
        ),
    ),
    RUN(
        fnName = "run",
        receiver = "this",
        returnValue = "람다 결과",
        bestUse = "객체 설정 + 최종 결과 계산",
        tip = JavaCompareTip(
            title = "run: 설정과 계산을 한 블록으로",
            diffSummary = "this로 프로퍼티에 바로 접근하면서 마지막 줄의 계산 결과를 반환합니다.",
            kotlinCode = """
                val summary = StringBuilder().run {
                    append("Hello, ")
                    append(name)
                    toString()
                }
            """,
            javaCode = """
                StringBuilder sb = new StringBuilder();
                sb.append("Hello, ");
                sb.append(name);
                String summary = sb.toString();
            """,
        ),
    ),
    ALSO(
        fnName = "also",
        receiver = "it",
        returnValue = "객체 자신",
        bestUse = "중간 로그 출력·검증 등 부가 작업",
        tip = JavaCompareTip(
            title = "also: 체이닝 중간에 로그 남기기",
            diffSummary = "객체를 그대로 돌려주면서 로깅이나 디버깅 같은 사이드 이펙트를 끼워 넣습니다.",
            kotlinCode = """
                val trimmed = text.trim().also { Log.d("TAG", "value=${'$'}it") }
            """,
            javaCode = """
                String trimmed = text.trim();
                Log.d("TAG", "value=" + trimmed);
            """,
        ),
    ),
    WITH(
        fnName = "with",
        receiver = "this",
        returnValue = "람다 결과",
        bestUse = "이미 있는 non-null 객체의 여러 메서드 호출",
        tip = JavaCompareTip(
            title = "with: 변수명 반복 제거",
            diffSummary = "확장 함수가 아니라 일반 함수로, 이미 존재하는 객체의 여러 메서드를 묶어 호출할 때 씁니다.",
            kotlinCode = """
                val info = with(text) { "길이=${'$'}length, 대문자=${'$'}{uppercase()}" }
            """,
            javaCode = """
                String info = "길이=" + text.length() + ", 대문자=" + text.toUpperCase();
            """,
        ),
    ),
}

/** 화면 상단 "Java 비교" 팝오버 내용. setter 반복 호출과 apply 비교. */
private val OVERVIEW_TIP = JavaCompareTip(
    title = "스코프 함수 5종 한눈에",
    diffSummary = "임시 변수 선언과 변수명 반복을 줄이는 Kotlin 고유 문법입니다. '참조 방식(it vs this)'과 '반환값(결과 vs 자신)' 2가지 기준으로 고릅니다.",
    kotlinCode = """
        // 객체 초기화 → apply / null 변환 → ?.let / 로그 → also
        val user = User().apply { name = "Kim" }.also { println(it) }
    """,
    javaCode = """
        // Java는 임시 변수 선언 후 setter/로그를 줄마다 작성
        User user = new User();
        user.setName("Kim");
        System.out.println(user);
    """,
)

/**
 * 스코프 함수 실습 화면. 칩으로 함수를 고르면 it/this, 반환값, 예시 코드가 함께 바뀐다.
 *
 * @param onBack 뒤로 가기 버튼을 눌렀을 때 호출된다.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScopeFunctionPractice(onBack: () -> Unit) {
    var selected by remember { mutableStateOf(ScopeKind.LET) }
    var input by rememberSaveable { mutableStateOf("  kotlin  ") }

    val (snippet, result) = when (selected) {
        ScopeKind.LET -> """
            input.let { it.trim().uppercase() }
        """ to input.let { it.trim().uppercase() }

        ScopeKind.APPLY -> """
            StringBuilder().apply {
                append("[")
                append(input.trim())
                append("]")
            }.toString()
        """ to StringBuilder().apply {
            append("[")
            append(input.trim())
            append("]")
        }.toString()

        ScopeKind.RUN -> """
            input.run { "원본 ${'$'}{length}자 → trim ${'$'}{trim().length}자" }
        """ to input.run { "원본 ${length}자 → trim ${trim().length}자" }

        ScopeKind.ALSO -> """
            var log = ""
            val out = input.trim().also { log = "로그 기록됨: '${'$'}it'" }
        """ to run {
            var log = ""
            val out = input.trim().also { log = "로그 기록됨: '$it'" }
            "반환값: '$out'  |  부가효과: $log"
        }

        ScopeKind.WITH -> """
            with(input.trim()) { "첫글자=${'$'}{firstOrNull()}, 길이=${'$'}length" }
        """ to with(input.trim()) { "첫글자=${firstOrNull() ?: "-"}, 길이=$length" }
    }

    PracticeScaffold(
        title = "스코프 함수",
        summary = "let, apply, run, also, with 중 하나를 골라 참조 방식(it/this)과 반환값 차이를 직접 비교해 보세요.",
        tags = listOf("let", "apply", "run", "also", "with"),
        overviewTip = OVERVIEW_TIP,
        onBack = onBack,
    ) {
        PracticeCard(
            title = "함수 선택 & 입력값",
            subtitle = "안드로이드에서 가장 자주 쓰는 5가지 스코프 함수",
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                ScopeKind.entries.forEach { kind ->
                    FilterChip(
                        selected = selected == kind,
                        onClick = { selected = kind },
                        label = { Text(kind.fnName) },
                    )
                }
            }
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("입력 문자열 (공백 포함 테스트 가능)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        PracticeCard(
            title = "${selected.fnName} 요약 & 실행 결과",
            subtitle = selected.bestUse,
            javaTip = selected.tip,
        ) {
            ResultRow(
                expression = "수신 객체 참조 / 반환값",
                result = "참조: ${selected.receiver}   |   반환: ${selected.returnValue}",
            )
            CodeSnippet(code = snippet, language = CodeLanguage.KOTLIN)
            ResultRow(
                expression = "실행 결과",
                result = result,
            )
        }
    }
}
