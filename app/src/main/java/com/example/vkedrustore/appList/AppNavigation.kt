package com.example.vkedrustore.appList

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.vkedrustore.appDetails.AppDetailsScreen

@Composable
fun AppNavigation(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "appList"
    ) {
        composable("appList") {
            AppListScreen(onAppClick = { navController.navigate("appDetails") })
        }

        composable(route = "appDetails") {
            AppDetailsScreen(onBackClick = { navController.popBackStack() })
        }
    }
}