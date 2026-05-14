package com.example.togalugombe.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.togalugombe.screens.ConnectScreen
import com.example.togalugombe.screens.GalleryScreen
import com.example.togalugombe.screens.HistoryScreen
import com.example.togalugombe.screens.HomeScreen
import com.example.togalugombe.screens.MoreScreen
import com.example.togalugombe.screens.ScanScreen
import com.example.togalugombe.screens.SplashScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // SPLASH SCREEN
        composable("splash") {
            SplashScreen(navController)
        }

        // HOME SCREEN
        composable("home") {
            HomeScreen(navController)
        }

        // GALLERY SCREEN
        composable("gallery") {
            GalleryScreen(navController)
        }

        // CONNECT SCREEN
        composable("connect") {
            ConnectScreen(navController)
        }

        // HISTORY SCREEN
        composable("history") {
            HistoryScreen(navController)
        }

        // MORE SCREEN
        composable("more") {
            MoreScreen(navController)
        }

        // SCAN SCREEN
        composable("scan") {
            ScanScreen(navController)
        }
    }
}