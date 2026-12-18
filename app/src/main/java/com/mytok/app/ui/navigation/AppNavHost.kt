package com.mytok.app.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mytok.app.data.AppViewModel
import com.mytok.app.data.AuthViewModel
import com.mytok.app.ui.screens.DashboardScreen
import com.mytok.app.ui.screens.LoginScreen
import com.mytok.app.ui.screens.AtelierScreen
import com.mytok.app.ui.screens.ClientListScreen
import com.mytok.app.ui.screens.ORScreen
import com.mytok.app.ui.screens.ChecklistScreen

@Composable
fun AppNavHost(innerPadding: PaddingValues) {
    val authViewModel: AuthViewModel = viewModel()
    val appViewModel: AppViewModel = viewModel()
    val isAuthenticated by authViewModel.isAuthenticated.collectAsState()
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = if (isAuthenticated) "dashboard" else "login",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { 
                    navController.navigate("dashboard") { 
                        popUpTo("login") { inclusive = true } 
                    }
                }
            )
        }
        composable("dashboard") {
            DashboardScreen(navController = navController)
        }
        composable("planning") {
            AtelierScreen(viewModel = appViewModel, onNavigate = { route -> navController.navigate(route) })
        }
        composable("clients") {
            ClientListScreen(viewModel = appViewModel, onNavigateToOR = { clientId -> navController.navigate("or") })
        }
        composable("or") {
            ORScreen(navController = navController, viewModel = appViewModel)
        }
        composable("checklist") {
            ChecklistScreen(onBack = { navController.popBackStack() })
        }
    }
}