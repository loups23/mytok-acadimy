package com.mytok.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mytok.app.ui.screens.DashboardScreen
import com.mytok.app.ui.screens.AtelierScreen
import com.mytok.app.ui.screens.ClientListScreen
import com.mytok.app.ui.screens.ORScreen
import com.mytok.app.ui.screens.ChecklistScreen

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") { 
            DashboardScreen(onNavigate = { route -> navController.navigate(route) }) 
        }
        composable("atelier") { 
            AtelierScreen(onNavigate = { route -> navController.navigate(route) }) 
        }
        composable("clients") { 
            ClientListScreen(onNavigate = { route -> navController.navigate(route) }) 
        }
        composable("or") { 
            ORScreen(onNavigateBack = { navController.popBackStack() }) 
        }
        composable("checklist") { 
            ChecklistScreen(onNavigateBack = { navController.popBackStack() }) 
        }
    }
}