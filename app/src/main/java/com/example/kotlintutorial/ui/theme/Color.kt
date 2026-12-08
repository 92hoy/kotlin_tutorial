package com.example.kotlintutorial.ui.theme

import androidx.compose.ui.graphics.Color

/*
 * 앱 전체 색상 팔레트. Theme.kt의 라이트/다크 colorScheme과 코드 하이라이트에서 사용한다.
 * 보라색은 Kotlin, 주황색은 Java를 뜻하도록 화면 전체에서 같은 의미로 씀.
 */

/** Kotlin 쪽을 나타내는 보라색 계열. */
val KotlinViolet = Color(0xFF6741D9)
val KotlinVioletLight = Color(0xFFA78BFA)
val KotlinVioletContainer = Color(0xFFEDE9FE)
val KotlinVioletDarkContainer = Color(0xFF2B2152)

/** Java 쪽을 나타내는 주황색 계열. */
val JavaCoral = Color(0xFFE85D3F)
val JavaCoralLight = Color(0xFFFF8C70)
val JavaCoralContainer = Color(0xFFFFEDE8)
val JavaCoralDarkContainer = Color(0xFF3E2019)

/** 보조 강조색(청록). 중급 단계 표시 등에 사용. */
val AccentTeal = Color(0xFF0D9488)
val AccentTealLight = Color(0xFF2DD4BF)
val AccentTealContainer = Color(0xFFCCFBF1)
val AccentTealDarkContainer = Color(0xFF133834)

/** 라이트 테마 배경, 표면, 글자색. */
val LightBackground = Color(0xFFF6F7FB)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFEEF0F6)
val LightOutline = Color(0xFFE2E6F0)
val LightTextPrimary = Color(0xFF131624)
val LightTextSecondary = Color(0xFF5A6178)

/** 다크 테마 배경, 표면, 글자색. */
val DarkBackground = Color(0xFF0E1117)
val DarkSurface = Color(0xFF161B26)
val DarkSurfaceVariant = Color(0xFF1F2636)
val DarkOutline = Color(0xFF2A3245)
val DarkTextPrimary = Color(0xFFF1F3F9)
val DarkTextSecondary = Color(0xFF9AA3B8)

/** 코드 블록 색. 앱 테마와 상관없이 항상 어두운 배경으로 보여 주기 위함. */
val CodeBackground = Color(0xFF1A1E2B)
val CodeBorder = Color(0xFF2B3247)
val CodeDefault = Color(0xFFE6E9F2)
val CodeKeyword = Color(0xFFC084FC)
val CodeString = Color(0xFF6EE7B7)
val CodeComment = Color(0xFF6B7590)
val CodeType = Color(0xFF7DD3FC)
val CodeNumber = Color(0xFFFBBF24)
