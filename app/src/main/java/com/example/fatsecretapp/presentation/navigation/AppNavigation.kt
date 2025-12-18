package com.example.fatsecretapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fatsecretapp.presentation.ui.DiaryScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "diary") {
        composable("diary") {
            DiaryScreen(
                onNavigateToAddFood = { mealId -> navController.navigate("add_food/$mealId") },
                onNavigateToProfile = { /* TODO implement profile */ }
            )
        }

        composable(
            "add_food/{mealId}",
            arguments = listOf(navArgument("mealId") { type = NavType.LongType })
        ) { backStackEntry ->
            val mealId = backStackEntry.arguments?.getLong("mealId") ?: 0L
            // AddFoodScreen(mealId = mealId, onBack = { navController.popBackStack() })
            // Нужно реализовать AddFoodScreen вызывая AddFoodViewModel
        }
    }
}