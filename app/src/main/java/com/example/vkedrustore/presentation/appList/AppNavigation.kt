package com.example.vkedrustore.presentation.appList

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vkedrustore.presentation.appDetails.AppDetailsScreen

@Composable
fun AppNavigation(modifier: Modifier,snackbarHostState: SnackbarHostState
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "appList"
    ) {
        composable("appList") {
            AppListScreen(snackbarHostState = snackbarHostState, onAppClick = { navController.navigate("appDetails") })
        }

        composable(route = "appDetails") {
            AppDetailsScreen(onBackClick = { navController.popBackStack() })
        }
    }
}