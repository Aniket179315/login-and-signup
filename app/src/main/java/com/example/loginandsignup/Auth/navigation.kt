package com.example.loginandsignup

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(viewModel: AuthViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = if (viewModel.isLoggedIn()) "home" else "login"
    ) {
        composable("login") {
            LoginScreen(navController, viewModel)
        }
        composable("signup") {
            SignupScreen(navController, viewModel)
        }
        composable("home") {
            HomeScreen(navController, viewModel)
        }
    }
}