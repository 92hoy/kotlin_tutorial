package com.example.kotlintutorial.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.components.PracticeCard
import com.example.kotlintutorial.ui.components.PracticeScaffold
import com.example.kotlintutorial.ui.components.ResultRow

private data class NullOpItem(
    val expression: String,
    val result: String,
    val tip: JavaCompareTip,
)

/**
 * 입력값에 대한 Kotlin null 안전 연산자 4종 결과를 계산하는 순수 함수.
 */
fun evaluateNullSafety(input: String?): List<Pair<String, String>> = listOf(
    "input?.length" to input?.length.toString(),
    "input?.length ?: 0" to (input?.length ?: 0).toString(),
    "input?.let { \"[\$it]\" }" to (input?.let { "[$it]" } ?: "실행 안 됨"),
    "input!!.length" to runCatching { input!!.length.toString() }
        .getOrElse { "예외: ${it::class.simpleName}" },
)

private val OVERVIEW_TIP = JavaCompareTip(
    title = "Null 안전성: 컴파일 타임 검사",
    diffSummary = "Kotlin은 타입 자체에 null 허용 여부(String vs String?)를 구분해 NPE를 컴파일 시점에 막습니다. Java는 런타임에서야 NPE가 터집니다.",
    kotlinCode = """
        val name: String? = null
        val len = name?.length ?: 0
    """,
    javaCode = """
        String name = null;
        int len = (name != null) ? name.length() : 0;
    """,
)

private val SAFE_CALL_TIP = JavaCompareTip(
    title = "안전 호출 (?.) vs if (x != null)",
    diffSummary = "null이면 호출을 건너뛰고 null을 반환해 중첩 if문을 없앱니다.",
    kotlinCode = "val len: Int? = input?.length",
    javaCode = "Integer len = (input != null) ? input.length() : null;",
)

private val ELVIS_TIP = JavaCompareTip(
    title = "엘비스 연산자 (?:) vs 삼항 연산자",
    diffSummary = "왼쪽 식이 null일 때 쓸 기본값을 한 줄로 지정합니다.",
    kotlinCode = "val len = input?.length ?: 0",
    javaCode = "int len = (input != null) ? input.length() : 0;",
)

private val LET_TIP = JavaCompareTip(
    title = "?.let 블록 vs null 체크 후 실행",
    diffSummary = "null이 아닐 때만 블록이 실행되며, 블록 안에서는 non-null it으로 안전하게 씁니다.",
    kotlinCode = """input?.let { "[${'$'}it]" }""",
    javaCode = """
        String res = null;
        if (input != null) { res = "[" + input + "]"; }
    """,
)

private val NOT_NULL_TIP = JavaCompareTip(
    title = "!! 단언 연산자",
    diffSummary = "Java처럼 강제로 접근합니다. null이면 즉시 NullPointerException이 발생하므로 꼭 필요할 때만 씁니다.",
    kotlinCode = "val len = input!!.length // null이면 NPE",
    javaCode = "int len = input.length(); // 기본 동작이 NPE 위험",
)

@Composable
fun NullSafetyPractice(onBack: () -> Unit) {
    var text by rememberSaveable { mutableStateOf("kotlin") }
    var isNull by rememberSaveable { mutableStateOf(false) }
    val input: String? = if (isNull) null else text

    val evaluated = evaluateNullSafety(input)
    val items = listOf(
        NullOpItem(evaluated[0].first, evaluated[0].second, SAFE_CALL_TIP),
        NullOpItem(evaluated[1].first, evaluated[1].second, ELVIS_TIP),
        NullOpItem(evaluated[2].first, evaluated[2].second, LET_TIP),
        NullOpItem(evaluated[3].first, evaluated[3].second, NOT_NULL_TIP),
    )

    PracticeScaffold(
        title = "Null 안전성",
        summary = "스위치로 입력값을 null로 바꿔 가며 ?. ?: let !! 연산자의 차이를 바로 확인해 보세요.",
        tags = listOf("String?", "?.", "?:", "?.let", "!!"),
        overviewTip = OVERVIEW_TIP,
        onBack = onBack,
    ) {
        PracticeCard(
            title = "입력값 설정",
            subtitle = "현재 값: ${input ?: "null"}",
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("문자열 입력") },
                enabled = !isNull,
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "값을 null로 전환",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Switch(checked = isNull, onCheckedChange = { isNull = it })
            }
        }

        PracticeCard(
            title = "연산자별 실행 결과",
            subtitle = "각 항목 오른쪽 'Java'를 누르면 Java 코드와 비교할 수 있어요",
        ) {
            items.forEach { item ->
                ResultRow(
                    expression = item.expression,
                    result = item.result,
                    javaTip = item.tip,
                )
            }
        }
    }
}
