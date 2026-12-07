package com.example.kotlintutorial.ui.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * 홈 화면 필터에 쓰는 학습 카테고리.
 */
enum class LessonCategory(val label: String) {
    BASICS("기초 문법"),
    FUNCTIONAL("함수형"),
    STATE_ASYNC("상태·비동기"),
}

/**
 * Kotlin 핵심 기초 실습 항목 하나를 나타내는 모델.
 */
data class Lesson(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: LessonCategory,
    val tags: List<String>,
    val icon: ImageVector,
    val content: @Composable (onBack: () -> Unit) -> Unit,
)
