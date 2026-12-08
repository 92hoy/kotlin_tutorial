package com.example.kotlintutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.kotlintutorial.ui.navigation.AppNavHost
import com.example.kotlintutorial.ui.theme.KotlinTutorialTheme

/** 앱의 유일한 Activity. 전역 라이트/다크 테마 전환과 Navigation 호스트를 실행한다. */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val systemDark = isSystemInDarkTheme()
            var darkOverride by rememberSaveable { mutableStateOf<Boolean?>(null) }
            val isDark = darkOverride ?: systemDark

            KotlinTutorialTheme(darkTheme = isDark) {
                AppNavHost(
                    isDarkTheme = isDark,
                    onToggleTheme = { darkOverride = !isDark },
                )
            }
        }
    }
}
