package com.sidia.tracker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sidia.tracker.di.AppModule
import com.sidia.tracker.feature.auth.presentation.LoginScreen
import com.sidia.tracker.feature.auth.presentation.LoginViewModel
import com.sidia.tracker.feature.dashboard.presentation.DashboardScreen
import com.sidia.tracker.feature.location.presentation.LocationScreen
import com.sidia.tracker.feature.location.presentation.LocationViewModel
import com.sidia.tracker.feature.users.presentation.UsersScreen
import com.sidia.tracker.feature.users.presentation.UsersViewModel

@Composable
fun AppNavGraph(appModule: AppModule) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            val viewModel = remember { LoginViewModel(appModule.loginUseCase) }
            LoginScreen(
                viewModel = viewModel,
                onLoggedIn = { navController.navigate("location") }
            )
        }
        composable("dashboard") {
            DashboardScreen(
                onOpenLocation = { navController.navigate("location") },
                onOpenUsers = { navController.navigate("users") }
            )
        }
        composable("location") {
            val viewModel = remember {
                LocationViewModel(
                    getLocationStreamUseCase = appModule.getLocationStreamUseCase,
                    sendLocationUseCase = appModule.sendLocationUseCase
                )
            }
            LocationScreen(viewModel = viewModel)
        }
        composable("users") {
            val viewModel = remember { UsersViewModel(appModule.getUsersUseCase) }
            UsersScreen(viewModel = viewModel)
        }
    }
}
