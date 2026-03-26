package com.example.vkedrustore.presentation.appList

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.vkedrustore.presentation.appDetails.AppDetailsScreen

@Composable
fun AppNavigation(
    modifier: Modifier, snackbarHostState: SnackbarHostState
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "appList"
    ) {
        composable("appList") {
            AppListScreen(snackbarHostState = snackbarHostState, onAppClick = { appId ->
                navController.navigate("appDetails/$appId")
            })
        }

        composable(
            route = "appDetails/{appId}",
            arguments = listOf(navArgument("appId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId") ?: ""
            requireNotNull(appId) { "appId is null" }
            AppDetailsScreen(appId = appId, onBackClick = { navController.popBackStack() })
        }
    }
}