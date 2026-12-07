package com.example.kotlintutorial.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.DataObject
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Shield
import com.example.kotlintutorial.ui.practice.CollectionPractice
import com.example.kotlintutorial.ui.practice.CoroutinePractice
import com.example.kotlintutorial.ui.practice.DataClassPractice
import com.example.kotlintutorial.ui.practice.ExtensionPractice
import com.example.kotlintutorial.ui.practice.NullSafetyPractice
import com.example.kotlintutorial.ui.practice.ScopeFunctionPractice
import com.example.kotlintutorial.ui.practice.SealedStatePractice

/**
 * 앱에서 제공하는 Kotlin 핵심 기초 7개 목록.
 */
val coreLessons: List<Lesson> = listOf(
    Lesson(
        id = "null-safety",
        title = "Null 안전성",
        subtitle = "컴파일 시점에 NPE를 막는 ?. ?: let !! 연산자",
        category = LessonCategory.BASICS,
        tags = listOf("String?", "?.", "?:", "?.let"),
        icon = Icons.Rounded.Shield,
        content = { onBack -> NullSafetyPractice(onBack) },
    ),
    Lesson(
        id = "data-class",
        title = "Data Class",
        subtitle = "보일러플레이트 없는 모델 선언, copy(), 구조 분해",
        category = LessonCategory.BASICS,
        tags = listOf("data class", "copy()", "== vs ==="),
        icon = Icons.Rounded.DataObject,
        content = { onBack -> DataClassPractice(onBack) },
    ),
    Lesson(
        id = "collections",
        title = "컬렉션 연산",
        subtitle = "stream() 없이 바로 체이닝하는 filter, map, groupBy",
        category = LessonCategory.FUNCTIONAL,
        tags = listOf("filter", "map", "groupBy"),
        icon = Icons.Rounded.FilterList,
        content = { onBack -> CollectionPractice(onBack) },
    ),
    Lesson(
        id = "extensions",
        title = "확장 함수",
        subtitle = "유틸 클래스 없이 String·Int에 바로 메서드 추가",
        category = LessonCategory.FUNCTIONAL,
        tags = listOf("String.xxx()", "Int.toWon()", "String?"),
        icon = Icons.Rounded.Extension,
        content = { onBack -> ExtensionPractice(onBack) },
    ),
    Lesson(
        id = "scope-functions",
        title = "스코프 함수",
        subtitle = "it/this와 반환값 기준으로 고르는 let, apply, run, also, with",
        category = LessonCategory.FUNCTIONAL,
        tags = listOf("let", "apply", "run", "also", "with"),
        icon = Icons.Rounded.AutoAwesome,
        content = { onBack -> ScopeFunctionPractice(onBack) },
    ),
    Lesson(
        id = "sealed-state",
        title = "Sealed 상태 & when",
        subtitle = "else 없이 모든 UI 상태를 검사하고 스마트 캐스트",
        category = LessonCategory.STATE_ASYNC,
        tags = listOf("sealed", "when", "스마트 캐스트"),
        icon = Icons.Rounded.AccountTree,
        content = { onBack -> SealedStatePractice(onBack) },
    ),
    Lesson(
        id = "coroutines",
        title = "코루틴 기초",
        subtitle = "콜백 지옥 없는 suspend, async 병렬 실행과 안전한 취소",
        category = LessonCategory.STATE_ASYNC,
        tags = listOf("suspend", "launch", "async/await"),
        icon = Icons.Rounded.Bolt,
        content = { onBack -> CoroutinePractice(onBack) },
    ),
)
