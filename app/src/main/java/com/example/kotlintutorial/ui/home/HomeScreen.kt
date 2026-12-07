package com.example.kotlintutorial.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.JavaCompareChip
import com.example.kotlintutorial.ui.components.JavaCompareTip
import com.example.kotlintutorial.ui.model.Lesson
import com.example.kotlintutorial.ui.model.LessonCategory
import com.example.kotlintutorial.ui.theme.CodeTextStyle

private val ANDROID_JAVA_VS_KOTLIN_TIP = JavaCompareTip(
    title = "Android: Java vs Kotlin 핵심 차이",
    diffSummary = "Kotlin은 Null 안전성, data class, 코루틴, Compose 선언형 UI로 Java 안드로이드 대비 코드량을 크게 줄이고 런타임 오류를 예방합니다.",
    kotlinCode = """
        // Kotlin + Compose: 상태 변경 시 UI 자동 갱신
        data class User(val name: String)
        val label = user?.name ?: "게스트"
        Text(text = label)
    """,
    javaCode = """
        // Java + XML: findViewById + 수동 null 체크
        TextView tv = findViewById(R.id.tvName);
        String label = (user != null && user.getName() != null)
            ? user.getName() : "게스트";
        tv.setText(label);
    """,
)

@Composable
private fun LessonCategory.tintContainer(): Color = when (this) {
    LessonCategory.BASICS -> MaterialTheme.colorScheme.primaryContainer
    LessonCategory.FUNCTIONAL -> MaterialTheme.colorScheme.tertiaryContainer
    LessonCategory.STATE_ASYNC -> MaterialTheme.colorScheme.secondaryContainer
}

@Composable
private fun LessonCategory.tintContent(): Color = when (this) {
    LessonCategory.BASICS -> MaterialTheme.colorScheme.onPrimaryContainer
    LessonCategory.FUNCTIONAL -> MaterialTheme.colorScheme.onTertiaryContainer
    LessonCategory.STATE_ASYNC -> MaterialTheme.colorScheme.onSecondaryContainer
}

/**
 * 개편된 홈 화면.
 * 카테고리 필터와 깔끔한 카드로 구성되어 탭 한 번으로 바로 Kotlin 실습 화면에 진입한다.
 */
@Composable
fun HomeScreen(
    lessons: List<Lesson>,
    onOpenLesson: (Lesson) -> Unit,
) {
    var selectedCategory by remember { mutableStateOf<LessonCategory?>(null) }
    val visibleLessons = remember(lessons, selectedCategory) {
        if (selectedCategory == null) lessons else lessons.filter { it.category == selectedCategory }
    }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "hero") {
                HeroHeader(totalCount = lessons.size)
            }

            item(key = "filters") {
                CategoryFilterRow(
                    selected = selectedCategory,
                    onSelect = { selectedCategory = it },
                )
            }

            items(visibleLessons, key = { it.id }) { lesson ->
                LessonCard(
                    lesson = lesson,
                    onClick = { onOpenLesson(lesson) },
                )
            }
        }
    }
}

@Composable
private fun HeroHeader(totalCount: Int) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer,
                ) {
                    Text(
                        text = "핵심 기초 ${totalCount}개",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
                JavaCompareChip(
                    tip = ANDROID_JAVA_VS_KOTLIN_TIP,
                    label = "Java vs Kotlin",
                )
            }

            Text(
                text = "Kotlin Tutorial",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = "Java 안드로이드 개발자를 위한 Kotlin 핵심 문법 실습장. " +
                    "항목을 눌러 바로 실행해 보고, 곳곳의 'Java 비교' 툴팁으로 차이를 확인하세요.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun CategoryFilterRow(
    selected: LessonCategory?,
    onSelect: (LessonCategory?) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        FilterChip(
            selected = selected == null,
            onClick = { onSelect(null) },
            label = { Text("전체") },
        )
        LessonCategory.entries.forEach { category ->
            FilterChip(
                selected = selected == category,
                onClick = { onSelect(category) },
                label = { Text(category.label) },
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LessonCard(
    lesson: Lesson,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Surface(
                modifier = Modifier.size(44.dp),
                shape = RoundedCornerShape(12.dp),
                color = lesson.category.tintContainer(),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = lesson.icon,
                        contentDescription = null,
                        tint = lesson.category.tintContent(),
                        modifier = Modifier.size(22.dp),
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = lesson.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    lesson.tags.forEach { tag ->
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                        ) {
                            Text(
                                text = tag,
                                style = CodeTextStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            )
                        }
                    }
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = "열기",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
