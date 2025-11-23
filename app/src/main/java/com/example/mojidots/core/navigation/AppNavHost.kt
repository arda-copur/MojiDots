package com.example.mojidots.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mojidots.feature.game.presentation.screen.GameScreen
import com.example.mojidots.feature.menu.presentation.screen.MenuScreen


sealed class Screen(val route: String) {
    data object Menu : Screen("menu")
    data object Game : Screen("game/{levelId}") {
        fun createRoute(levelId: Int) = "game/$levelId"
    }
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: String = Screen.Menu.route
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Menu.route) {
            MenuScreen(
                onPlayClick = { levelId ->
                    // Navigate to current level (from saved progress)
                    navController.navigate(Screen.Game.createRoute(levelId))
                }
            )
        }
        composable(
            route = Screen.Game.route,
            arguments = listOf(navArgument("levelId") { type = NavType.IntType })
        ) { backStackEntry ->
            val levelId = backStackEntry.arguments?.getInt("levelId") ?: 1
            GameScreen(
                levelId = levelId,
                onBack = { navController.popBackStack(Screen.Menu.route, false) },
                onNextLevel = {
                    // Navigate to next level
                    navController.navigate(Screen.Game.createRoute(levelId + 1)) {
                        // Pop the current game instance to avoid stacking games
                        popUpTo(Screen.Game.createRoute(levelId)) { inclusive = true }
                    }
                }
            )
        }
    }
}
