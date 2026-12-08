package com.example.kotlintutorial.ui.practice

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.components.PracticeCard
import com.example.kotlintutorial.ui.components.PracticeScaffold
import com.example.kotlintutorial.ui.components.ResultRow

/** 화면 상단 "Java 비교" 팝오버 내용. *Utils 정적 메서드와 확장 함수 비교. */
private val OVERVIEW_TIP = JavaCompareTip(
    title = "확장 함수 vs Java *Utils 정적 메서드",
    diffSummary = "상속이나 유틸 클래스 없이 String·Int 같은 기존 타입에 메서드를 자연스럽게 덧붙입니다.",
    kotlinCode = """
        fun String.isEmail(): Boolean = matches(EMAIL_REGEX)
        val ok = "dev@kotlin.org".isEmail()
    """,
    javaCode = """
        // Java는 정적 유틸 클래스를 따로 만들어야 함
        boolean ok = StringUtils.isEmail("dev@kotlin.org");
    """,
)

/** Int.toWon() 카드의 Java 비교 팝오버 내용. */
private val INT_EXT_TIP = JavaCompareTip(
    title = "기본 타입(Int) 확장 함수",
    diffSummary = "Java는 int 기본 타입에 메서드를 붙일 수 없지만, Kotlin은 12000.toWon()처럼 직접 호출합니다.",
    kotlinCode = """
        fun Int.toWon(): String = String.format("%,d원", this)
        val price = 15000.toWon() // "15,000원"
    """,
    javaCode = """
        String price = PriceUtils.toWon(15000);
    """,
)

/** String?.orDash() 카드의 Java 비교 팝오버 내용. null 수신 확장 함수. */
private val NULLABLE_EXT_TIP = JavaCompareTip(
    title = "Nullable 수신 타입 (String?.orDash())",
    diffSummary = "수신 타입을 String?로 선언하면 null 값에도 안전하게 바로 호출할 수 있습니다.",
    kotlinCode = """
        fun String?.orDash() = this?.takeIf { it.isNotBlank() } ?: "-"
        val out = nullableText.orDash()
    """,
    javaCode = """
        String out = (text != null && !text.isBlank()) ? text : "-";
    """,
)

/**
 * 확장 함수 실습 화면. 입력값에 isEmail, maskMiddle, toWon, orDash 등을 적용한 결과를 보여 준다.
 * 함수 본문은 ExtensionFunctions.kt에 있고 단위 테스트로 검증함.
 *
 * @param onBack 뒤로 가기 버튼을 눌렀을 때 호출된다.
 */
@Composable
fun ExtensionPractice(onBack: () -> Unit) {
    var text by rememberSaveable { mutableStateOf("hello@kotlin.org") }
    var priceText by rememberSaveable { mutableStateOf("24500") }
    val price = priceText.toIntOrNull() ?: 0

    PracticeScaffold(
        title = "확장 함수",
        summary = "String, Int, Nullable 타입에 직접 붙인 확장 함수와 확장 프로퍼티를 입력값으로 테스트해 보세요.",
        tags = listOf("fun String.xxx()", "val String.prop", "String?.orDash()"),
        overviewTip = OVERVIEW_TIP,
        onBack = onBack,
    ) {
        PracticeCard(
            title = "문자열 · 숫자 입력",
            subtitle = "입력할 때마다 확장 함수 결과가 실시간으로 바뀝니다",
        ) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("문자열 (이메일 또는 문장)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = priceText,
                onValueChange = { input -> priceText = input.filter { it.isDigit() } },
                label = { Text("금액 (숫자)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        PracticeCard(
            title = "확장 함수 실행 결과",
            subtitle = "마치 원래 String/Int에 있던 메서드처럼 호출",
        ) {
            ResultRow(
                expression = "text.isEmail()",
                result = if (text.isEmail()) "true (이메일 형식)" else "false",
                javaTip = OVERVIEW_TIP,
            )
            ResultRow(
                expression = "text.maskMiddle()",
                result = text.maskMiddle(),
            )
            ResultRow(
                expression = "text.wordCount (확장 프로퍼티)",
                result = "${text.wordCount}개 단어",
            )
            ResultRow(
                expression = "text.ifBlank { null }.orDash()",
                result = text.ifBlank { null }.orDash(),
                javaTip = NULLABLE_EXT_TIP,
            )
            ResultRow(
                expression = "$price.toWon()",
                result = price.toWon(),
                javaTip = INT_EXT_TIP,
            )
        }
    }
}
