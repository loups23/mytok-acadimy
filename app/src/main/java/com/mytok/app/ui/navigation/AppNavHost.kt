package com.mytok.app.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CarRental
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Handyman
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.TireRepair
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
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
import com.mytok.app.ui.screens.InvoiceScreen
import com.mytok.app.ui.screens.LocationOccasionScreen
import com.mytok.app.ui.screens.ORScreen
import com.mytok.app.ui.screens.PneusScreen
import com.mytok.app.ui.screens.ServicesScreen

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val category: String = "Général"
) {
    object Dashboard : Screen("dashboard", "Cockpit", Icons.Rounded.Dashboard, "Atelier")
    object Atelier : Screen("atelier", "Planning", Icons.Rounded.Build, "Atelier")
    object Clients : Screen("clients", "Clients", Icons.Rounded.People, "Atelier")
    object OR : Screen("or", "Ordres R.", Icons.Rounded.ReceiptLong, "Atelier")
    object Checklist : Screen("checklist", "Contrôles", Icons.Rounded.Checklist, "Atelier")
    object Facture : Screen("facture", "Factures", Icons.Rounded.ReceiptLong, "Atelier")
    object Pneus : Screen("pneus", "Pneus", Icons.Rounded.TireRepair, "Commerce")
    object Services : Screen("services", "Forfaits", Icons.Rounded.Handyman, "Commerce")
    object SosDepannage : Screen("sos_depannage", "SOS 24/7", Icons.Rounded.LocalShipping, "Assistance")
    object Location : Screen("location", "Location", Icons.Rounded.CarRental, "Véhicules")
    object Occasions : Screen("occasions", "Occasions", Icons.Rounded.DirectionsCar, "Véhicules")
}

val navItems = listOf(
    Screen.Dashboard,
    Screen.Atelier,
    Screen.Pneus,
    Screen.Services,
    Screen.SosDepannage,
    Screen.Location,
    Screen.Occasions,
    Screen.Clients,
    Screen.OR,
    Screen.Checklist,
    Screen.Facture
)

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    viewModel: AppViewModel = viewModel()
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Screen.Dashboard.route
    var showDeleteAccountDialog by remember { mutableStateOf(false) }
    var showGdprPrivacyDialog by remember { mutableStateOf(false) }

    val depannages by viewModel.demandesDepannage.collectAsState()
    val pendingSosCount = depannages.count { it.statut == "EN_ATTENTE" || it.statut == "EN_ROUTE" }

    BackHandler(enabled = currentRoute != Screen.Dashboard.route) {
        navController.navigate(Screen.Dashboard.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        containerColor = Color(0xFF05050A),
        topBar = {
            HeaderBar(
                onDeleteAccountClick = { showDeleteAccountDialog = true },
                onPrivacyClick = { showGdprPrivacyDialog = true }
            )
        },
        bottomBar = {
            CyberpunkBottomBar(
                currentRoute = currentRoute,
                pendingSosCount = pendingSosCount,
                onNavigate = { route ->
                    if (currentRoute != route) {
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    viewModel = viewModel,
                    onNavigateToOR = { navController.navigate(Screen.OR.route) },
                    onNavigateToChecklist = { navController.navigate(Screen.Checklist.route) },
                    onNavigateToPneus = { navController.navigate(Screen.Pneus.route) },
                    onNavigateToSos = { navController.navigate(Screen.SosDepannage.route) },
                    onNavigateToServices = { navController.navigate(Screen.Services.route) },
                    onNavigateToPlanning = { navController.navigate(Screen.Atelier.route) }
                )
            }
            composable(Screen.Atelier.route) {
                AtelierScreen(viewModel = viewModel)
            }
            composable(Screen.Clients.route) {
                ClientListScreen(
                    viewModel = viewModel,
                    onClientClick = { navController.navigate(Screen.OR.route) }
                )
            }
            composable(Screen.OR.route) {
                ORScreen(
                    viewModel = viewModel,
                    onNavigateToFacture = { navController.navigate(Screen.Facture.route) }
                )
            }
            composable(Screen.Checklist.route) {
                ChecklistScreen(viewModel = viewModel)
            }
            composable(Screen.Facture.route) {
                InvoiceScreen(viewModel = viewModel)
            }
            composable(Screen.Pneus.route) {
                PneusScreen(viewModel = viewModel)
            }
            composable(Screen.Services.route) {
                ServicesScreen(viewModel = viewModel)
            }
            composable(Screen.SosDepannage.route) {
                DepannageSosScreen(viewModel = viewModel)
            }
            composable(Screen.Location.route) {
                LocationOccasionScreen(
                    viewModel = viewModel,
                    initialTab = 0
                )
            }
            composable(Screen.Occasions.route) {
                LocationOccasionScreen(
                    viewModel = viewModel,
                    initialTab = 1
                )
            }
        }
    }

    if (showDeleteAccountDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteAccountDialog = false },
            containerColor = Color(0xFF0E101B),
            titleContentColor = Color(0xFFFF3366),
            textContentColor = Color(0xFFF0F4FC),
            title = { Text("Supprimer mon compte ?", fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    "Conformément au RGPD et aux exigences Google Play / App Store, " +
                    "cette action effacera irrévocablement vos identifiants, vos ordres de réparation " +
                    "en cache local et vos clés d'accès atelier. Les données fiscales légales de facturation " +
                    "restent archivées selon le code du commerce."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteAccountDialog = false
                    }
                ) {
                    Text("Confirmer la suppression", color = Color(0xFFFF3366), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteAccountDialog = false }) {
                    Text("Annuler", color = Color(0xFF00FFF5))
                }
            }
        )
    }

    if (showGdprPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showGdprPrivacyDialog = false },
            containerColor = Color(0xFF0E101B),
            titleContentColor = Color(0xFF00FFF5),
            textContentColor = Color(0xFF8B98B5),
            title = { Text("Protection des données & RGPD", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("DMS Atelier Pro applique le standard européen de protection des données (RGPD).", color = Color.White)
                    Text("• Données véhicules (VIN, immat) strictement réservées au carnet d'entretien.")
                    Text("• Aucune vente ou partage public des historiques d'ordres de réparation.")
                    Text("• Téléphone de secours SOS 24/7 uniquement utilisé pendant l'assistance.")
                    Text("Contact DPO : privacy@mytok-garage.com")
                }
            },
            confirmButton = {
                TextButton(onClick = { showGdprPrivacyDialog = false }) {
                    Text("Fermer", color = Color(0xFF00FFF5), fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
private fun HeaderBar(
    onDeleteAccountClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    Surface(
        color = Color(0xDE05050A),
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .border(1.dp, Brush.horizontalGradient(listOf(Color(0x5500FFF5), Color(0x33FF00FF), Color(0x1100FFF5))))
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            justifyContent = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AsyncImage(
                    model = "https://base44.app/api/apps/6a73dafbd70e4f1d49e770b7/files/mp/public/6a73dafbd70e4f1d49e770b7/815f38b222d3e4b535b7ede1d5fcf891_icon.png",
                    contentDescription = "Logo Garage DMS Pro",
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(10.dp))
                        .shadow(8.dp, RoundedCornerShape(10.dp), spotColor = Color(0xFF00FFF5)),
                    contentScale = ContentScale.Crop
                )
                Column {
                    Text(
                        text = "DMS ATELIER PRO",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        color = Color.White
                    )
                    Text(
                        text = "PNEUS • SERVICES • SOS 24/7",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp,
                        color = Color(0xFFFF00FF)
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                IconButton(
                    onClick = onPrivacyClick,
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Checklist,
                        contentDescription = "RGPD & Mentions",
                        tint = Color(0xFF8B98B5)
                    )
                }
                IconButton(
                    onClick = onDeleteAccountClick,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFF3366))
                    )
                }
            }
        }
    }
}

@Composable
private fun CyberpunkBottomBar(
    currentRoute: String,
    pendingSosCount: Int,
    onNavigate: (String) -> Unit
) {
    Surface(
        color = Color(0xF0080B14),
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .border(1.dp, Color(0x3300FFF5))
    ) {
        val scrollState = rememberScrollState()
        Row(
            modifier = Modifier
                .fillMaxSize()
                .horizontalScroll(scrollState)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            navItems.forEach { item ->
                val selected = currentRoute == item.route
                val activeBrush = Brush.verticalGradient(
                    listOf(Color(0xFF00FFF5).copy(alpha = 0.25f), Color.Transparent)
                )

                Box(
                    modifier = Modifier
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (selected) activeBrush else Color.Transparent)
                        .border(
                            width = if (selected) 1.dp else 0.dp,
                            color = if (selected) Color(0xFF00FFF5) else Color.Transparent,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable { onNavigate(item.route) }
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        if (item.route == Screen.SosDepannage.route && pendingSosCount > 0) {
                            BadgedBox(
                                badge = {
                                    Badge(
                                        containerColor = Color(0xFFFF3366),
                                        contentColor = Color.White
                                    ) {
                                        Text(text = pendingSosCount.toString(), fontSize = 10.sp)
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.title,
                                    tint = if (selected) Color(0xFF00FFF5) else Color(0xFF8B98B5),
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        } else {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                tint = if (selected) Color(0xFF00FFF5) else Color(0xFF8B98B5),
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = item.title,
                            fontSize = 11.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            color = if (selected) Color(0xFF00FFF5) else Color(0xFF8B98B5)
                        )
                    }
                }
            }
        }
    }
}
