package com.example.kotlintutorial.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlintutorial.ui.model.SkillLevel
import com.example.kotlintutorial.ui.theme.JavaCoral
import com.example.kotlintutorial.ui.theme.KotlinViolet

/** 하단 네비게이션 바 탭 정의. */
enum class MainTab(
    val label: String,
    val icon: ImageVector,
) {
    HOME("실습", Icons.Rounded.Home),
    LEVELS("단계 비교", Icons.Rounded.Layers),
    BRIDGE("Java→Kt", Icons.AutoMirrored.Rounded.CompareArrows),
}

@Composable
fun SkillLevel.containerColor(): Color = when (this) {
    SkillLevel.BEGINNER -> MaterialTheme.colorScheme.primaryContainer
    SkillLevel.INTERMEDIATE -> MaterialTheme.colorScheme.tertiaryContainer
    SkillLevel.ADVANCED -> MaterialTheme.colorScheme.secondaryContainer
}

@Composable
fun SkillLevel.contentColor(): Color = when (this) {
    SkillLevel.BEGINNER -> MaterialTheme.colorScheme.onPrimaryContainer
    SkillLevel.INTERMEDIATE -> MaterialTheme.colorScheme.onTertiaryContainer
    SkillLevel.ADVANCED -> MaterialTheme.colorScheme.onSecondaryContainer
}

private val HEADER_OVERVIEW_TIP = JavaCompareTip(
    title = "Android: Java vs Kotlin 핵심 차이",
    diffSummary = "Kotlin은 Null 안전성, data class, 확장·스코프 함수, 코루틴과 Compose로 Java 안드로이드 대비 코드량을 크게 줄이고 런타임 오류를 예방합니다.",
    kotlinCode = """
        data class User(val name: String)
        val label = user?.name ?: "게스트"
        Text(text = label)
    """,
    javaCode = """
        TextView tv = findViewById(R.id.tvName);
        String label = (user != null && user.getName() != null)
            ? user.getName() : "게스트";
        tv.setText(label);
    """,
)

/**
 * 브랜드 배지, 다크모드 토글, Java 비교 툴팁을 담은 상단 헤더.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopHeader(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
) {
    Column {
        TopAppBar(
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(KotlinViolet, JavaCoral),
                                ),
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "K",
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp,
                        )
                    }
                    Column {
                        Text(
                            text = "Kotlin Tutorial",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "Java 개발자를 위한 핵심 실습",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            },
            actions = {
                JavaCompareChip(
                    tip = HEADER_OVERVIEW_TIP,
                    label = "Java 비교",
                )
                IconButton(onClick = onToggleTheme) {
                    Icon(
                        imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = if (isDarkTheme) "라이트 모드로 전환" else "다크 모드로 전환",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
    }
}

/**
 * 3개 핵심 탭(실습 / 단계 비교 / Java→Kt)으로 구성된 하단 네비게이션 바.
 */
@Composable
fun AppBottomNavBar(
    currentTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
) {
    Column {
        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp,
        ) {
            MainTab.entries.forEach { tab ->
                val selected = tab == currentTab
                NavigationBarItem(
                    selected = selected,
                    onClick = { onSelectTab(tab) },
                    icon = {
                        Icon(
                            imageVector = tab.icon,
                            contentDescription = tab.label,
                        )
                    },
                    label = {
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                )
            }
        }
    }
}

/**
 * 홈, 단계 비교, Java→Kt 탭 하단에 붙는 미니 푸터.
 * 앱 이름과 버전, 단계별 핵심, AI 도구 활용 안내를 보여 준다.
 *
 * @param modifier 바깥 여백 등 배치 설정.
 */
@Composable
fun AppFooter(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = "Kotlin Tutorial · Compose",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                ) {
                    Text(
                        text = "v2.1",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    )
                }
            }
            Text(
                text = "Java에서 Kotlin으로 넘어갈 때 꼭 필요한 7가지 핵심만 담았음.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            // AI 도구 활용 사실을 앱 안에서도 밝히기 위함.
            Text(
                text = "✨ 이 앱은 AI 도구(Claude, Gemini)를 활용해 기획하고 구현했음.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                SkillLevel.entries.forEach { level ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(level.contentColor()),
                        )
                        Text(
                            text = "${level.label}: ${level.shortFocus}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
