package com.example.kotlintutorial.ui.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.kotlintutorial.ui.components.JavaCompareTip

/**
 * 초급 · 중급 · 고급 단계 구분과 각 단계의 기술 차이 요약.
 */
enum class SkillLevel(
    val label: String,
    val shortFocus: String,
    val headline: String,
    val diffFromJava: String,
    val compareTip: JavaCompareTip,
) {
    BEGINNER(
        label = "초급",
        shortFocus = "안전성·모델",
        headline = "NPE 차단 & 보일러플레이트 제거",
        diffFromJava = "Java의 반복적인 null 체크와 POJO 코드를 타입 시스템과 한 줄 선언으로 줄입니다.",
        compareTip = JavaCompareTip(
            title = "초급 핵심: 안전한 기본 문법",
            diffSummary = "가장 먼저 체감하는 차이입니다. 컴파일러가 null을 검사하고, data class가 getter/equals/copy를 자동 생성합니다.",
            kotlinCode = """
                data class User(val name: String?)
                val display = user.name ?: "익명"
            """,
            javaCode = """
                // POJO getter/equals 직접 작성 + 수동 null 체크
                String display = (user.getName() != null)
                    ? user.getName() : "익명";
            """,
        ),
    ),
    INTERMEDIATE(
        label = "중급",
        shortFocus = "함수형·표현력",
        headline = "유틸 클래스·for문 없는 간결한 체이닝",
        diffFromJava = "stream()/collect()나 *Utils 정적 메서드 없이 읽기 쉬운 함수형 파이프라인으로 표현합니다.",
        compareTip = JavaCompareTip(
            title = "중급 핵심: 함수형 & 확장",
            diffSummary = "컬렉션 연산, 확장 함수, 스코프 함수(let/apply)를 조합해 임시 변수와 중첩 코드를 크게 줄입니다.",
            kotlinCode = """
                items.filter { it.active }
                    .map { it.price.toWon() }
                    .also { println(it) }
            """,
            javaCode = """
                List<String> out = items.stream()
                    .filter(Item::isActive)
                    .map(i -> PriceUtils.toWon(i.getPrice()))
                    .collect(Collectors.toList());
            """,
        ),
    ),
    ADVANCED(
        label = "고급",
        shortFocus = "상태·비동기",
        headline = "컴파일러 상태 검증 & 콜백 없는 비동기",
        diffFromJava = "sealed로 UI 상태를 안전하게 분기하고, 코루틴으로 비동기 코드를 동기 코드처럼 작성합니다.",
        compareTip = JavaCompareTip(
            title = "고급 핵심: 상태 설계 & 코루틴",
            diffSummary = "안드로이드 실무 구조의 핵심입니다. 상태 누락은 컴파일러가 잡고, 비동기 취소와 스레드 전환은 코루틴이 맡습니다.",
            kotlinCode = """
                val state: UiState = fetchData() // suspend
                when (state) {
                    is UiState.Success -> show(state.data)
                    is UiState.Error -> showError(state.msg)
                }
            """,
            javaCode = """
                executor.execute(() -> {
                    // 콜백 + instanceof 캐스팅 + 수동 취소 관리
                    mainHandler.post(() -> handleResult(res));
                });
            """,
        ),
    ),
}

/**
 * Kotlin 핵심 기초 실습 항목 모델.
 */
data class Lesson(
    val id: String,
    val title: String,
    val subtitle: String,
    val level: SkillLevel,
    val tags: List<String>,
    val icon: ImageVector,
    val content: @Composable (onBack: () -> Unit) -> Unit,
)
