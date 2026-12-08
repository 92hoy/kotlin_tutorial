package com.example.kotlintutorial.ui.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.CodeLanguage
import com.example.kotlintutorial.ui.components.CodeSnippet
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.components.PracticeCard
import com.example.kotlintutorial.ui.components.PracticeScaffold
import com.example.kotlintutorial.ui.components.ResultRow

/**
 * 실습 화면의 로딩 상태. 대기, 로딩, 성공, 실패 네 가지뿐임을 타입으로 고정한다.
 *
 * Kotlin 포인트: sealed라서 when에서 하나라도 빠뜨리면 컴파일 에러가 난다.
 */
private sealed interface LoadState {
    data object Idle : LoadState
    data object Loading : LoadState
    data class Success(val items: List<String>) : LoadState
    data class Error(val code: Int, val message: String) : LoadState
}

/** 화면 상단 "Java 비교" 팝오버 내용. instanceof 분기와 sealed + when 비교. */
private val OVERVIEW_TIP = JavaCompareTip(
    title = "sealed + when vs Java instanceof/switch",
    diffSummary = "상태별 데이터를 다르게 담으면서도 컴파일러가 모든 분기를 검사해 누락을 막고, 분기 안에서 자동 스마트 캐스트합니다.",
    kotlinCode = """
        when (state) {
            LoadState.Idle -> "대기"
            LoadState.Loading -> "로딩 중"
            is LoadState.Success -> "${'$'}{state.items.size}건 완료"
            is LoadState.Error -> "오류 ${'$'}{state.code}"
        } // else 불필요!
    """,
    javaCode = """
        if (state instanceof Success) {
            Success s = (Success) state; // 직접 캐스팅 필요
            return s.getItems().size() + "건 완료";
        } else if (state instanceof Error) {
            Error e = (Error) state;
            return "오류 " + e.getCode();
        }
    """,
)

/** 스마트 캐스트 카드의 Java 비교 팝오버 내용. 명시적 캐스팅과 비교. */
private val SMART_CAST_TIP = JavaCompareTip(
    title = "스마트 캐스트 (Smart Cast)",
    diffSummary = "is로 타입을 확인한 순간 별도 형변환 없이 해당 하위 타입의 프로퍼티에 바로 접근합니다.",
    kotlinCode = """
        is LoadState.Error -> "${'$'}{state.code}: ${'$'}{state.message}"
    """,
    javaCode = """
        if (state instanceof Error) {
            Error err = (Error) state;
            return err.getCode() + ": " + err.getMessage();
        }
    """,
)

/**
 * sealed 상태와 when 실습 화면. 칩으로 상태를 바꾸면 when 분기 결과가 바뀐다.
 *
 * Kotlin 포인트: `is Success`로 확인한 뒤에는 캐스팅 없이 바로 items에 접근한다(스마트 캐스트).
 *
 * @param onBack 뒤로 가기 버튼을 눌렀을 때 호출된다.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SealedStatePractice(onBack: () -> Unit) {
    var state by remember { mutableStateOf<LoadState>(LoadState.Idle) }

    val options: List<Pair<String, LoadState>> = listOf(
        "Idle" to LoadState.Idle,
        "Loading" to LoadState.Loading,
        "Success" to LoadState.Success(listOf("Kotlin", "Compose", "Coroutines")),
        "Error" to LoadState.Error(404, "데이터를 찾을 수 없음"),
    )

    // else 없이 모든 하위 타입을 컴파일러가 완전성 검사한다.
    val renderedMessage = when (val s = state) {
        LoadState.Idle -> "요청 대기 중 (데이터 없음)"
        LoadState.Loading -> "서버에서 데이터를 불러오는 중..."
        is LoadState.Success -> "성공 (${s.items.size}건): ${s.items.joinToString(", ")}"
        is LoadState.Error -> "실패 [HTTP ${s.code}]: ${s.message}"
    }

    val matchedBranch = when (state) {
        LoadState.Idle -> "LoadState.Idle -> \"요청 대기 중\""
        LoadState.Loading -> "LoadState.Loading -> \"불러오는 중...\""
        is LoadState.Success -> "is LoadState.Success -> s.items (${(state as LoadState.Success).items.size}건)"
        is LoadState.Error -> "is LoadState.Error -> \"HTTP ${(state as LoadState.Error).code}\""
    }

    PracticeScaffold(
        title = "Sealed 상태 & when",
        summary = "안드로이드 UI 상태(대기·로딩·성공·오류)를 전환하며 else 없는 when과 스마트 캐스트를 확인해 보세요.",
        tags = listOf("sealed interface", "data object", "when", "스마트 캐스트"),
        overviewTip = OVERVIEW_TIP,
        onBack = onBack,
    ) {
        PracticeCard(
            title = "UI 상태 전환",
            subtitle = "각 상태가 서로 다른 프로퍼티를 안전하게 보유합니다",
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                options.forEach { (label, target) ->
                    FilterChip(
                        selected = state::class == target::class,
                        onClick = { state = target },
                        label = { Text(label) },
                    )
                }
            }
            ResultRow(
                expression = "when (state) 결과",
                result = renderedMessage,
                javaTip = SMART_CAST_TIP,
            )
            ResultRow(
                expression = "매칭된 분기",
                result = matchedBranch,
            )
        }

        PracticeCard(
            title = "sealed interface 정의",
            subtitle = "상태 추가 시 when에서 빠뜨리면 컴파일 에러 발생",
            javaTip = OVERVIEW_TIP,
        ) {
            CodeSnippet(
                code = """
                    sealed interface LoadState {
                        data object Idle : LoadState
                        data object Loading : LoadState
                        data class Success(val items: List<String>) : LoadState
                        data class Error(val code: Int, val message: String) : LoadState
                    }
                """,
                language = CodeLanguage.KOTLIN,
            )
        }
    }
}
