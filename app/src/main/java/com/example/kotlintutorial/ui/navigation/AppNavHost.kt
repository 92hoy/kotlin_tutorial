package com.example.kotlintutorial.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlintutorial.ui.home.HomeScreen
import com.example.kotlintutorial.ui.model.coreLessons

private const val ROUTE_HOME = "home"
private const val ROUTE_PRACTICE = "practice/{id}"

/**
 * 홈 → 실습 화면 2단계로 단순화된 Navigation 호스트.
 */
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ROUTE_HOME) {
        composable(ROUTE_HOME) {
            HomeScreen(
                lessons = coreLessons,
                onOpenLesson = { lesson -> navController.navigate("practice/${lesson.id}") },
            )
        }
        composable(ROUTE_PRACTICE) { entry ->
            val id = entry.arguments?.getString("id")
            val lesson = coreLessons.firstOrNull { it.id == id }
            lesson?.content { navController.popBackStack() }
        }
    }
}
