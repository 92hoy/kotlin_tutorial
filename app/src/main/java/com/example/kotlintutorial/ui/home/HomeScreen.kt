package com.example.kotlintutorial.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.kotlintutorial.ui.components.AppFooter
import com.example.kotlintutorial.ui.components.JavaCompareChip
import com.example.kotlintutorial.ui.components.containerColor
import com.example.kotlintutorial.ui.components.contentColor
import com.example.kotlintutorial.ui.model.Lesson
import com.example.kotlintutorial.ui.model.SkillLevel
import com.example.kotlintutorial.ui.theme.CodeTextStyle
import com.example.kotlintutorial.ui.theme.KotlinViolet

/**
 * 메인 실습 홈 화면.
 * - 그라데이션 히어로 배너
 * - 초급 · 중급 · 고급 기술 차이 한눈에 보기 + 필터 스트립
 * - 탭 한 번으로 진입하는 7종 실습 카드
 * - 하단 미니 푸터
 */
@Composable
fun HomeScreen(
    lessons: List<Lesson>,
    onOpenLesson: (Lesson) -> Unit,
    onOpenLevelCompare: () -> Unit,
) {
    var selectedLevel by remember { mutableStateOf<SkillLevel?>(null) }
    val countByLevel = remember(lessons) { lessons.groupingBy { it.level }.eachCount() }
    val visibleLessons = remember(lessons, selectedLevel) {
        if (selectedLevel == null) lessons else lessons.filter { it.level == selectedLevel }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "hero") {
            HeroBanner(
                totalCount = lessons.size,
                onOpenLevelCompare = onOpenLevelCompare,
            )
        }

        item(key = "tier-strip") {
            SkillTierStrip(
                selected = selectedLevel,
                countByLevel = countByLevel,
                onSelect = { clicked ->
                    selectedLevel = if (selectedLevel == clicked) null else clicked
                },
            )
        }

        // 특정 단계가 선택되면 해당 단계의 Java 대비 핵심 차이를 1줄 배너로 표시
        selectedLevel?.let { level ->
            item(key = "tier-callout-${level.name}") {
                SelectedTierCallout(
                    level = level,
                    onReset = { selectedLevel = null },
                )
            }
        }

        item(key = "list-header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = selectedLevel?.let { "${it.label} 실습 (${visibleLessons.size})" }
                        ?: "전체 실습 (${visibleLessons.size})",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                if (selectedLevel != null) {
                    Text(
                        text = "전체 보기",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { selectedLevel = null }
                            .padding(horizontal = 6.dp, vertical = 2.dp),
                    )
                }
            }
        }

        items(visibleLessons, key = { it.id }) { lesson ->
            LessonCard(
                lesson = lesson,
                onClick = { onOpenLesson(lesson) },
            )
        }

        item(key = "footer") {
            AppFooter()
        }
    }
}

@Composable
private fun HeroBanner(
    totalCount: Int,
    onOpenLevelCompare: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(KotlinViolet, Color(0xFF4727A8)),
                ),
            )
            .padding(20.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.16f),
                ) {
                    Text(
                        text = "핵심 기초 ${totalCount}종",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onOpenLevelCompare),
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.22f),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "초·중·고급 차이",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(13.dp),
                        )
                    }
                }
            }

            Text(
                text = "직접 만지며 익히는\nKotlin 핵심 문법",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
            )

            Text(
                text = "카드를 눌러 바로 실습하고, 곳곳의 'Java 비교' 툴팁으로 네이티브 Java와의 차이를 빠르게 확인하세요.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.86f),
            )
        }
    }
}

/**
 * 초급 · 중급 · 고급 3단계의 핵심 포인트를 한눈에 보고 바로 필터링하는 컴팩트 스트립.
 */
@Composable
private fun SkillTierStrip(
    selected: SkillLevel?,
    countByLevel: Map<SkillLevel, Int>,
    onSelect: (SkillLevel) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        SkillLevel.entries.forEach { level ->
            val isSelected = selected == level
            val count = countByLevel[level] ?: 0
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable { onSelect(level) },
                shape = RoundedCornerShape(14.dp),
                color = if (isSelected) level.containerColor() else MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    width = if (isSelected) 1.5.dp else 1.dp,
                    color = if (isSelected) level.contentColor() else MaterialTheme.colorScheme.outline,
                ),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = level.label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = level.contentColor(),
                        )
                        Text(
                            text = "${count}개",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Text(
                        text = level.shortFocus,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

@Composable
private fun SelectedTierCallout(
    level: SkillLevel,
    onReset: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = level.containerColor().copy(alpha = 0.55f),
        border = BorderStroke(1.dp, level.contentColor().copy(alpha = 0.25f)),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "${level.label} 포인트 · ${level.headline}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                )
                JavaCompareChip(tip = level.compareTip, label = "코드 차이")
            }
            Text(
                text = level.diffFromJava,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = "필터 해제하기",
                style = MaterialTheme.typography.labelSmall,
                color = level.contentColor(),
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .clickable(onClick = onReset),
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
                color = lesson.level.containerColor(),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = lesson.icon,
                        contentDescription = null,
                        tint = lesson.level.contentColor(),
                        modifier = Modifier.size(22.dp),
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = lesson.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = lesson.level.containerColor(),
                    ) {
                        Text(
                            text = lesson.level.label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = lesson.level.contentColor(),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        )
                    }
                }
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
