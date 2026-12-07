package com.example.kotlintutorial.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlintutorial.ui.components.AppBottomNavBar
import com.example.kotlintutorial.ui.components.AppTopHeader
import com.example.kotlintutorial.ui.components.MainTab
import com.example.kotlintutorial.ui.home.HomeScreen
import com.example.kotlintutorial.ui.home.JavaBridgeScreen
import com.example.kotlintutorial.ui.home.LevelCompareScreen
import com.example.kotlintutorial.ui.model.coreLessons

private const val ROUTE_MAIN = "main"
private const val ROUTE_PRACTICE = "practice/{id}"

/**
 * 상단 헤더 + 하단 3탭 네비게이션을 갖춘 메인 셸과 전체 화면 실습 화면을 연결한다.
 */
@Composable
fun AppNavHost(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
) {
    val navController = rememberNavController()
    var currentTab by rememberSaveable { mutableStateOf(MainTab.HOME) }

    NavHost(navController = navController, startDestination = ROUTE_MAIN) {
        composable(ROUTE_MAIN) {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                topBar = {
                    AppTopHeader(
                        isDarkTheme = isDarkTheme,
                        onToggleTheme = onToggleTheme,
                    )
                },
                bottomBar = {
                    AppBottomNavBar(
                        currentTab = currentTab,
                        onSelectTab = { currentTab = it },
                    )
                },
            ) { padding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                ) {
                    when (currentTab) {
                        MainTab.HOME -> HomeScreen(
                            lessons = coreLessons,
                            onOpenLesson = { lesson -> navController.navigate("practice/${lesson.id}") },
                            onOpenLevelCompare = { currentTab = MainTab.LEVELS },
                        )

                        MainTab.LEVELS -> LevelCompareScreen(
                            lessons = coreLessons,
                            onOpenLesson = { lesson -> navController.navigate("practice/${lesson.id}") },
                        )

                        MainTab.BRIDGE -> JavaBridgeScreen()
                    }
                }
            }
        }
        composable(ROUTE_PRACTICE) { entry ->
            val id = entry.arguments?.getString("id")
            val lesson = coreLessons.firstOrNull { it.id == id }
            lesson?.content { navController.popBackStack() }
        }
    }
}
