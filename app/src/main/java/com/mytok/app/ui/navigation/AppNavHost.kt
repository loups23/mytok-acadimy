package com.mytok.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mytok.app.ui.screens.CatalogueScreen
import com.mytok.app.ui.screens.DetailFormationScreen
import com.mytok.app.ui.screens.HomeScreen
import com.mytok.app.ui.screens.LessonPlayerScreen
import com.mytok.app.ui.screens.ProfileScreen
import com.mytok.app.ui.screens.QuizScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val current = backStack?.destination?.route ?: "home"
    val tabs = listOf(
        Triple("home", "Accueil", Icons.Filled.Home),
        Triple("catalogue", "Formations", Icons.Filled.School),
        Triple("profil", "Profil", Icons.Filled.Person)
    )

    Scaffold(
        containerColor = Color(0xFF08080C),
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF0C0C16)) {
                tabs.forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = current == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF00FFF5),
                            selectedTextColor = Color(0xFF00FFF5),
                            indicatorColor = Color(0x339D00FF),
                            unselectedIconColor = Color(0xFF959EB8),
                            unselectedTextColor = Color(0xFF959EB8)
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(navController = navController, startDestination = "home", modifier = Modifier.padding(padding)) {
            composable("home") { HomeScreen() }
            composable("catalogue") {
                CatalogueScreen(onNavigateToDetail = { id -> navController.navigate("detail/$id") })
            }
            composable("detail/{formationId}") { entry ->
                DetailFormationScreen(
                    formationId = entry.arguments?.getString("formationId") ?: "",
                    onBack = { navController.popBackStack() },
                    onStartLesson = { lessonId -> navController.navigate("player/$lessonId") }
                )
            }
            composable("player/{lessonId}") { entry ->
                LessonPlayerScreen(
                    lessonId = entry.arguments?.getString("lessonId") ?: "",
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable("quiz/{moduleId}") { entry ->
                QuizScreen(navController = navController, moduleId = entry.arguments?.getString("moduleId") ?: "")
            }
            composable("profil") { ProfileScreen() }
        }
    }
}
