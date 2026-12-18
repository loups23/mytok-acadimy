package com.mytok.app.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CarCrash
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.MiscellaneousServices
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.PostAdd
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.TireRepair
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.mytok.app.data.AppViewModel
import com.mytok.app.ui.screens.AtelierScreen
import com.mytok.app.ui.screens.ChecklistScreen
import com.mytok.app.ui.screens.ClientListScreen
import com.mytok.app.ui.screens.DashboardScreen
import com.mytok.app.ui.screens.DepannageSosScreen
import com.mytok.app.ui.screens.GoogleAuthScreen
import com.mytok.app.ui.screens.InvoiceScreen
import com.mytok.app.ui.screens.LocationOccasionScreen
import com.mytok.app.ui.screens.ORScreen
import com.mytok.app.ui.screens.PneusScreen
import com.mytok.app.ui.screens.ServicesScreen
import com.mytok.app.ui.screens.WelcomeShowcaseScreen
import kotlinx.coroutines.launch

sealed class Screen(val route: String, val title: String, val icon: ImageVector?) {
    object Welcome : Screen("welcome", "Vitrine", Icons.Rounded.Storefront)
    object Auth : Screen("auth", "Connexion", Icons.Rounded.AccountCircle)
    object Dashboard : Screen("dashboard", "Accueil", Icons.Rounded.Speed)
    object Atelier : Screen("atelier", "Atelier", Icons.Rounded.Build)
    object Clients : Screen("clients", "Clients", Icons.Rounded.People)
    object Pneus : Screen("pneus", "Pneus", Icons.Rounded.TireRepair)
    object Services : Screen("services", "Forfaits", Icons.Rounded.MiscellaneousServices)
    object DepannageSos : Screen("depannage", "SOS 24/7", Icons.Rounded.CarCrash)
    object LocationOccasion : Screen("location_occasion", "Véhicules", Icons.Rounded.DirectionsCar)
    object OR : Screen("or_create", "Créer OR", Icons.Rounded.PostAdd)
    object Checklist : Screen("checklist", "Checklist", Icons.Rounded.FactCheck)
    object Invoice : Screen("invoice", "Facture", Icons.Rounded.ReceiptLong)
}

@Composable
fun AppNavHost(
    innerPadding: PaddingValues = PaddingValues(0.dp),
    navController: NavHostController = rememberNavController(),
    appViewModel: AppViewModel = viewModel()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val bottomNavItems = listOf(
        Screen.Dashboard,
        Screen.Atelier,
        Screen.Clients,
        Screen.Pneus,
        Screen.Services,
        Screen.DepannageSos,
        Screen.LocationOccasion
    )

    val isAuthOrWelcome = currentRoute == Screen.Welcome.route || currentRoute == Screen.Auth.route
    val showTopHeader = !isAuthOrWelcome
    val showBottomBar = !isAuthOrWelcome

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        containerColor = Color(0xFF05050A),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            if (showTopHeader) {
                AppTopHeader(
                    onLogoClick = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Dashboard.route) { inclusive = true }
                        }
                    },
                    onAuthClick = {
                        navController.navigate(Screen.Auth.route)
                    }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF070913))
                        .border(1.dp, Color(0xFF00FFF5).copy(alpha = 0.15f))
                ) {
                    val navScrollState = rememberScrollState()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(navScrollState)
                            .padding(vertical = 4.dp, horizontal = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        bottomNavItems.forEach { screen ->
                            val isSelected = currentRoute == screen.route
                            val activeBorderBrush = Brush.linearGradient(
                                listOf(Color(0xFF00FFF5), Color(0xFF9D00FF))
                            )
                            
                            Box(
                                modifier = Modifier
                                    .height(52.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (isSelected) Color(0xFF00FFF5).copy(alpha = 0.12f)
                                        else Color(0xFF0E101B)
                                    )
                                    .then(
                                        if (isSelected) Modifier.border(1.dp, activeBorderBrush, RoundedCornerShape(12.dp))
                                        else Modifier.border(1.dp, Color.White.copy(alpha = 0.06f), RoundedCornerShape(12.dp))
                                    )
                                    .clickable {
                                        if (currentRoute != screen.route) {
                                            navController.navigate(screen.route) {
                                                popUpTo(Screen.Dashboard.route) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    }
                                    .padding(horizontal = 14.dp, vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    screen.icon?.let {
                                        Icon(
                                            imageVector = it,
                                            contentDescription = screen.title,
                                            modifier = Modifier.size(20.dp),
                                            tint = if (isSelected) Color(0xFF00FFF5) else Color(0xFF8B98B5)
                                        )
                                    }
                                    Text(
                                        text = screen.title,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) Color(0xFF00FFF5) else Color(0xFF8B98B5)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    ) { scaffoldPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Welcome.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(scaffoldPadding)
        ) {
            composable(Screen.Welcome.route) {
                WelcomeShowcaseScreen(
                    onNavigateToAuth = {
                        navController.navigate(Screen.Auth.route)
                    },
                    onOpenDirectVisitor = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = false }
                        }
                    }
                )
            }

            composable(Screen.Auth.route) {
                GoogleAuthScreen(
                    onAuthSuccess = { email, name ->
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Bienvenue $name ($email)")
                        }
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = true }
                        }
                    },
                    onBackToWelcome = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    viewModel = appViewModel,
                    onNavigateToOR = { navController.navigate(Screen.OR.route) },
                    onNavigateToClients = { navController.navigate(Screen.Clients.route) },
                    onNavigateToAtelier = { navController.navigate(Screen.Atelier.route) },
                    onNavigateToPneus = { navController.navigate(Screen.Pneus.route) },
                    onNavigateToServices = { navController.navigate(Screen.Services.route) },
                    onNavigateToDepannage = { navController.navigate(Screen.DepannageSos.route) },
                    onNavigateToLocation = { navController.navigate(Screen.LocationOccasion.route) }
                )
            }

            composable(Screen.Atelier.route) {
                AtelierScreen(
                    viewModel = appViewModel,
                    onNavigateToOR = { navController.navigate(Screen.OR.route) },
                    onNavigateToChecklist = { navController.navigate(Screen.Checklist.route) },
                    onNavigateToInvoice = { navController.navigate(Screen.Invoice.route) }
                )
            }

            composable(Screen.Clients.route) {
                ClientListScreen(
                    viewModel = appViewModel,
                    onSelectClient = { client ->
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Client sélectionné : ${client.nom}")
                        }
                    }
                )
            }

            composable(Screen.Pneus.route) {
                PneusScreen(
                    onSelectPneu = { pneu ->
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Pneu ajouté au devis : ${pneu.marque} ${pneu.dimension}")
                        }
                    }
                )
            }

            composable(Screen.Services.route) {
                ServicesScreen(
                    onBookService = { service ->
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Réservation forfait : ${service.titre}")
                        }
                    }
                )
            }

            composable(Screen.DepannageSos.route) {
                DepannageSosScreen(
                    onRequestIntervention = { type, coords ->
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Assistance dépannage en route : $type")
                        }
                    }
                )
            }

            composable(Screen.LocationOccasion.route) {
                LocationOccasionScreen(
                    onReserveVehicule = { vehicule ->
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Option posée sur : ${vehicule.titre}")
                        }
                    },
                    onContactVendeur = { vehicule ->
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Contact commercial ouvert pour : ${vehicule.titre}")
                        }
                    }
                )
            }

            composable(Screen.OR.route) {
                ORScreen(
                    viewModel = appViewModel,
                    onBack = { navController.popBackStack() },
                    onSaved = { navController.navigate(Screen.Atelier.route) }
                )
            }

            composable(Screen.Checklist.route) {
                ChecklistScreen(
                    viewModel = appViewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Invoice.route) {
                InvoiceScreen(
                    viewModel = appViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
private fun AppTopHeader(
    onLogoClick: () -> Unit,
    onAuthClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color(0xFF05050A))
            .border(1.dp, Color(0xFF00FFF5).copy(alpha = 0.2f))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable { onLogoClick() }
                .padding(4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AsyncImage(
                model = "https://base44.app/api/apps/6a73dafbd70e4f1d49e770b7/files/mp/public/6a73dafbd70e4f1d49e770b7/815f38b222d3e4b535b7ede1d5fcf891_icon.png",
                contentDescription = "Garage MyTok Logo",
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )
            Column {
                Text(
                    text = "MYTOK GARAGE",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "DMS EXPERT 2026",
                    color = Color(0xFFFF00FF),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
            }
        }

        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(Color(0xFF0E101B))
                .border(1.dp, Color(0xFF00FFF5).copy(alpha = 0.4f), CircleShape)
                .clickable { onAuthClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.AccountCircle,
                contentDescription = "Profil / Connexion",
                tint = Color(0xFF00FFF5),
                modifier = Modifier.size(24.dp)
            )
        }
    }
}