package com.example.kotlintutorial.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = KotlinViolet,
    onPrimary = Color.White,
    primaryContainer = KotlinVioletContainer,
    onPrimaryContainer = KotlinViolet,
    secondary = JavaCoral,
    onSecondary = Color.White,
    secondaryContainer = JavaCoralContainer,
    onSecondaryContainer = JavaCoral,
    tertiary = AccentTeal,
    onTertiary = Color.White,
    tertiaryContainer = AccentTealContainer,
    onTertiaryContainer = AccentTeal,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = LightOutline,
    outlineVariant = LightOutline,
)

private val DarkColorScheme = darkColorScheme(
    primary = KotlinVioletLight,
    onPrimary = Color(0xFF1A103D),
    primaryContainer = KotlinVioletDarkContainer,
    onPrimaryContainer = KotlinVioletLight,
    secondary = JavaCoralLight,
    onSecondary = Color(0xFF3A120A),
    secondaryContainer = JavaCoralDarkContainer,
    onSecondaryContainer = JavaCoralLight,
    tertiary = AccentTealLight,
    onTertiary = Color(0xFF062925),
    tertiaryContainer = AccentTealDarkContainer,
    onTertiaryContainer = AccentTealLight,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkOutline,
    outlineVariant = DarkOutline,
)

/**
 * 앱 전역 테마. 시스템 다크 모드에 자동 대응한다.
 */
@Composable
fun KotlinTutorialTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppTypography,
        content = content,
    )
}
