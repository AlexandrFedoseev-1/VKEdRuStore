package com.example.vkedrustore.presentation.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vkedrustore.presentation.appDetails.AppDetailsScreen
import com.example.vkedrustore.presentation.appList.AppListScreen

@Composable
fun AppNavigation(
    modifier: Modifier, snackbarHostState: SnackbarHostState
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppListRoute
    ) {
        composable<AppListRoute> {
            AppListScreen(snackbarHostState = snackbarHostState, onAppClick = { appId ->
                navController.navigate(AppDetailsRoute(appId))
            })
        }

        composable<AppDetailsRoute> { backStackEntry ->
            AppDetailsScreen(onBackClick = { navController.popBackStack() })
        }
    }
}