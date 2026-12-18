package com.mytok.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mytok.app.ui.screens.CatalogueScreen
import com.mytok.app.ui.screens.HomeScreen
import com.mytok.app.ui.screens.ProfileScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                val screens = listOf("home", "catalogue", "profile")
                screens.forEach { route ->
                    NavigationBarItem(
                        icon = { 
                            val icon = when(route) {
                                "home" -> Icons.Rounded.Home
                                "catalogue" -> Icons.Rounded.LibraryBooks
                                else -> Icons.Rounded.AccountCircle
                            }
                            Icon(icon, contentDescription = null, modifier = Modifier.size(24.dp))
                        },
                        selected = currentRoute == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        modifier = Modifier.size(48.dp).minimumInteractiveComponentSize()
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { HomeScreen() }
            composable("catalogue") { CatalogueScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}