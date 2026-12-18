package com.mytok.app.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AirportShuttle
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.DriveEta
import androidx.compose.material.icons.rounded.ElectricCar
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.LocalGasStation
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Stars
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton

data class VehiculeLocation(
    val id: String,
    val nom: String,
    val categorie: String,
    val tarifJour: Double,
    val caution: Double,
    val transmission: String,
    val places: Int,
    val imageUrl: String,
    val dispo: Boolean
)

data class VehiculeOccasion(
    val id: String,
    val marqueModele: String,
    val annee: Int,
    val kilometrage: Int,
    val carburant: String,
    val boite: String,
    val prixTTC: Double,
    val garantieMois: Int,
    val imageUrl: String,
    val labelAtelier: String
)

@Composable
fun LocationOccasionScreen(
    onNavigateBack: () -> Unit
) {
    var selectedTabIndex by remember { mutableStateOf(0) }
    var showSuccessDialog by remember { mutableStateOf(false) }
    var successMessage by remember { mutableStateOf("") }
    var selectedRentalForBooking by remember { mutableStateOf<VehiculeLocation?>(null) }
    var selectedOccasionForTrial by remember { mutableStateOf<VehiculeOccasion?>(null) }
    var selectedOccasionForReprise by remember { mutableStateOf<VehiculeOccasion?>(null) }

    val rentalFleet = remember {
        listOf(
            VehiculeLocation(
                id = "L01",
                nom = "Renault Clio V E-Tech",
                categorie = "Citadine Courtoisie",
                tarifJour = 29.0,
                caution = 450.0,
                transmission = "Automatique",
                places = 5,
                imageUrl = "https://images.unsplash.com/photo-1619767886558-efdc259cde1a?auto=format&fit=crop&w=800&q=80",
                dispo = true
            ),
            VehiculeLocation(
                id = "L02",
                nom = "Peugeot 2008 GT Line",
                categorie = "SUV Urbain Premium",
                tarifJour = 45.0,
                caution = 600.0,
                transmission = "Automatique",
                places = 5,
                imageUrl = "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?auto=format&fit=crop&w=800&q=80",
                dispo = true
            ),
            VehiculeLocation(
                id = "L03",
                nom = "Renault Master III L2H2",
                categorie = "Utilitaire Dépannage & Fret",
                tarifJour = 65.0,
                caution = 800.0,
                transmission = "Manuelle",
                places = 3,
                imageUrl = "https://images.unsplash.com/photo-1570125909232-eb263c188f7e?auto=format&fit=crop&w=800&q=80",
                dispo = false
            ),
            VehiculeLocation(
                id = "L04",
                nom = "Tesla Model 3 Dual Motor",
                categorie = "Berline Électrique VIP",
                tarifJour = 79.0,
                caution = 950.0,
                transmission = "Direct Drive",
                places = 5,
                imageUrl = "https://images.unsplash.com/photo-1560958089-b8a1929cea89?auto=format&fit=crop&w=800&q=80",
                dispo = true
            )
        )
    }

    val occasionFleet = remember {
        listOf(
            VehiculeOccasion(
                id = "OCC01",
                nomMarqueModele = "Audi A3 Sportback 35 TFSI S-Line",
                annee = 2022,
                kilometrage = 34500,
                carburant = "Hybride Essence",
                boite = "S-Tronic 7",
                prixTTC = 28900.0,
                garantieMois = 24,
                imageUrl = "https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?auto=format&fit=crop&w=800&q=80",
                labelAtelier = "Contrôle 120 Pts + Vidange Neuve"
            ),
            VehiculeOccasion(
                id = "OCC02",
                nomMarqueModele = "BMW Série 1 118d M Sport",
                annee = 2021,
                kilometrage = 48200,
                carburant = "Diesel Euro 6d",
                boite = "Automatique 8",
                prixTTC = 24500.0,
                garantieMois = 12,
                imageUrl = "https://images.unsplash.com/photo-1555215695-3004980ad54e?auto=format&fit=crop&w=800&q=80",
                labelAtelier = "Pneus Neufs + Plaquettes Céramiques"
            ),
            VehiculeOccasion(
                id = "OCC03",
                nomMarqueModele = "Volkswagen Tiguan 2.0 TDI R-Line",
                annee = 2020,
                kilometrage = 61000,
                carburant = "Diesel 4Motion",
                boite = "DSG7",
                prixTTC = 29800.0,
                garantieMois = 12,
                imageUrl = "https://images.unsplash.com/photo-1541899481282-d53bffe3c35d?auto=format&fit=crop&w=800&q=80",
                labelAtelier = "Courroie Distri Récente & CT Vierge"
            ),
            VehiculeOccasion(
                id = "OCC04",
                nomMarqueModele = "Toyota Yaris Cross Hybride Trail",
                annee = 2023,
                kilometrage = 18900,
                carburant = "Full Hybride",
                boite = "e-CVT",
                prixTTC = 22400.0,
                garantieMois = 36,
                imageUrl = "https://images.unsplash.com/photo-1580273916550-e323be2ae537?auto=format&fit=crop&w=800&q=80",
                labelAtelier = "Garantie Constructeur Préservée"
            )
        )
    }

    var rentalCategoryFilter by remember { mutableStateOf("Tous") }
    val filteredRentals = remember(rentalCategoryFilter, rentalFleet) {
        if (rentalCategoryFilter == "Tous") rentalFleet
        else rentalFleet.filter { it.categorie.contains(rentalCategoryFilter, ignoreCase = true) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF05050A))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowBack,
                            contentDescription = "Retour",
                            tint = Color(0xFF00FFF5)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    AsyncImage(
                        model = "https://base44.app/api/apps/6a73dafbd70e4f1d49e770b7/files/mp/public/6a73dafbd70e4f1d49e770b7/815f38b222d3e4b535b7ede1d5fcf891_icon.png",
                        contentDescription = "Logo Garage DMS",
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(8.dp))
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "DMS MOBILITÉ",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "LOCATION & OCCASION",
                            color = Color(0xFFFF00FF),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 1.2.sp
                        )
                    }
                }

                Surface(
                    color = Color(0x2200FFF5),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x5500FFF5))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Security,
                            contentDescription = null,
                            tint = Color(0xFF00FFF5),
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "CERTIFIÉ ATELIER",
                            color = Color(0xFF00FFF5),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Tab Switcher Néon
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .background(Color(0xFF0D1224), RoundedCornerShape(14.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (selectedTabIndex == 0)
                                Brush.horizontalGradient(listOf(Color(0xFF00FFF5), Color(0xFF9D00FF)))
                            else Color.Transparent
                        )
                        .clickable { selectedTabIndex = 0 },
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.DirectionsCar,
                            contentDescription = null,
                            tint = if (selectedTabIndex == 0) Color(0xFF05050A) else Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Location & Courtoisie",
                            color = if (selectedTabIndex == 0) Color(0xFF05050A) else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (selectedTabIndex == 1)
                                Brush.horizontalGradient(listOf(Color(0xFFFF00FF), Color(0xFF9D00FF)))
                            else Color.Transparent
                        )
                        .clickable { selectedTabIndex = 1 },
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = if (selectedTabIndex == 1) Color.White else Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Véhicules d'Occasion",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // Corps d'écran selon l'onglet
            if (selectedTabIndex == 0) {
                // Filtres Catégories Location
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val filters = listOf("Tous", "Citadine", "SUV", "Utilitaire", "VIP")
                    filters.forEach { filter ->
                        val isSelected = rentalCategoryFilter == filter
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { rentalCategoryFilter = filter },
                            color = if (isSelected) Color(0x3300FFF5) else Color(0x11FFFFFF),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isSelected) Color(0xFF00FFF5) else Color(0x22FFFFFF)
                            )
                        ) {
                            Text(
                                text = filter,
                                color = if (isSelected) Color(0xFF00FFF5) else Color.LightGray,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(filteredRentals) { vehicule ->
                        RentalVehicleCard(
                            vehicule = vehicule,
                            onBookClick = { selectedRentalForBooking = vehicule }
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Reprise Immédiate Garage",
                                        color = Color(0xFF00FFF5),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                    Text(
                                        text = "Estimez la reprise de l'ancien véhicule de votre client pour financer son occasion révisée.",
                                        color = Color.LightGray,
                                        fontSize = 11.sp
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color(0x33FF00FF),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFF00FF))
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Repeat,
                                        contentDescription = "Reprise",
                                        tint = Color(0xFFFF00FF),
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .size(24.dp)
                                    )
                                }
                            }
                        }
                    }

                    items(occasionFleet) { occasion ->
                        OccasionVehicleCard(
                            occasion = occasion,
                            onTrialClick = { selectedOccasionForTrial = occasion },
                            onRepriseClick = { selectedOccasionForReprise = occasion }
                        )
                    }
                }
            }
        }

        // Dialogs
        if (selectedRentalForBooking != null) {
            BookingRentalDialog(
                vehicule = selectedRentalForBooking!!,
                onDismiss = { selectedRentalForBooking = null },
                onConfirm = { client, days ->
                    val total = selectedRentalForBooking!!.tarifJour * days
                    selectedRentalForBooking = null
                    successMessage = "Réservation confirmée pour $client : ${days} jour(s) à ${String.format("%.2f", total)} € TTC. Contrat de prêt et caution préenregistrés au dossier."
                    showSuccessDialog = true
                }
            )
        }

        if (selectedOccasionForTrial != null) {
            TrialRequestDialog(
                occasion = selectedOccasionForTrial!!,
                onDismiss = { selectedOccasionForTrial = null },
                onConfirm = { client, tel, creneau ->
                    val modele = selectedOccasionForTrial!!.nomMarqueModele
                    selectedOccasionForTrial = null
                    successMessage = "Essai planifié le $creneau pour $client ($tel) sur $modele. Le véhicule a été préparé en zone d'accueil."
                    showSuccessDialog = true
                }
            )
        }

        if (selectedOccasionForReprise != null) {
            TradeInDialog(
                targetOccasion = selectedOccasionForReprise!!,
                onDismiss = { selectedOccasionForReprise = null },
                onCalculate = { immat, km, estimation ->
                    val modele = selectedOccasionForReprise!!.nomMarqueModele
                    val solde = selectedOccasionForReprise!!.prixTTC - estimation
                    selectedOccasionForReprise = null
                    successMessage = "Estimation de reprise validée ($immat, $km km) : ${String.format("%.0f", estimation)} € TTC déduits pour l'achat de $modele. Reste à financer : ${String.format("%.0f", solde)} € TTC."
                    showSuccessDialog = true
                }
            )
        }

        if (showSuccessDialog) {
            Dialog(onDismissRequest = { showSuccessDialog = false }) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFF0E1222),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF00FF88)),
                    modifier = Modifier.padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = Color(0xFF00FF88),
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "OPÉRATION VALIDÉE",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = successMessage,
                            color = Color(0xFFCDD5E7),
                            fontSize = 12.sp,
                            lineHeight = 16.sp
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Button(
                            onClick = { showSuccessDialog = false },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FF88)),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text(
                                text = "Fermer & Retour Atelier",
                                color = Color(0xFF05050A),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RentalVehicleCard(
    vehicule: VehiculeLocation,
    onBookClick: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(12.dp))
            ) {
                AsyncImage(
                    model = vehicule.imageUrl,
                    contentDescription = vehicule.nom,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xAA05050A))
                            )
                        )
                )
                Surface(
                    color = if (vehicule.dispo) Color(0xDD00FF88) else Color(0xDDFF3366),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                ) {
                    Text(
                        text = if (vehicule.dispo) "DISPONIBLE PARC" else "EN COURS D'USAGE",
                        color = Color(0xFF05050A),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Surface(
                    color = Color(0xAA0E1222),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                ) {
                    Text(
                        text = "${String.format("%.0f", vehicule.tarifJour)} € / jour",
                        color = Color(0xFF00FFF5),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = vehicule.nom,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = vehicule.categorie,
                color = Color(0xFFFF00FF),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoPill(icon = Icons.Rounded.Speed, label = vehicule.transmission)
                InfoPill(icon = Icons.Rounded.DriveEta, label = "${vehicule.places} Places")
                InfoPill(icon = Icons.Rounded.Payments, label = "Caution ${String.format("%.0f", vehicule.caution)}€")
            }

            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onBookClick,
                enabled = vehicule.dispo,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00FFF5),
                    disabledContainerColor = Color(0x3300FFF5)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.CalendarMonth,
                    contentDescription = null,
                    tint = Color(0xFF05050A),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (vehicule.dispo) "Attribuer au Client / Réserver" else "Actuellement Prêté",
                    color = Color(0xFF05050A),
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
fun OccasionVehicleCard(
    occasion: VehiculeOccasion,
    onTrialClick: () -> Unit,
    onRepriseClick: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(12.dp))
            ) {
                AsyncImage(
                    model = occasion.imageUrl,
                    contentDescription = occasion.nomMarqueModele,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xAA05050A))
                            )
                        )
                )
                Surface(
                    color = Color(0xDD00FFF5),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Stars,
                            contentDescription = null,
                            tint = Color(0xFF05050A),
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Garantie ${occasion.garantieMois} Mois Atelier",
                            color = Color(0xFF05050A),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Surface(
                    color = Color(0xCC0E1222),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                ) {
                    Text(
                        text = "${String.format("%,.0f", occasion.prixTTC)} € TTC",
                        color = Color(0xFF00FF88),
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = occasion.nomMarqueModele,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = occasion.labelAtelier,
                color = Color(0xFFFFAA00),
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                InfoPill(icon = Icons.Rounded.Speed, label = "${String.format("%,d", occasion.kilometrage)} km")
                InfoPill(icon = Icons.Rounded.LocalGasStation, label = occasion.carburant)
                InfoPill(icon = Icons.Rounded.DriveEta, label = occasion.boite)
            }

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onTrialClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF222944)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF00FFF5)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text(
                        text = "Demander Essai",
                        color = Color(0xFF00FFF5),
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }

                Button(
                    onClick = onRepriseClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF00FF)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Repeat,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Calculer Reprise",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun InfoPill(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Surface(
        color = Color(0x18FFFFFF),
        shape = RoundedCornerShape(8.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x22FFFFFF))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF8B98B5),
                modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                color = Color(0xFFD4DCED),
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun BookingRentalDialog(
    vehicule: VehiculeLocation,
    onDismiss: () -> Unit,
    onConfirm: (client: String, days: Int) -> Unit
) {
    var clientName by remember { mutableStateOf("") }
    var daysCount by remember { mutableStateOf("2") }
    var clientPhone by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = Color(0xFF0F1424),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF00FFF5)),
            modifier = Modifier.padding(8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Prêt / Location Client",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    IconButton(onClick = onDismiss, modifier = Modifier.size(48.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Fermer",
                            tint = Color.LightGray
                        )
                    }
                }

                Text(
                    text = "${vehicule.nom} • ${String.format("%.0f", vehicule.tarifJour)} €/jour",
                    color = Color(0xFF00FFF5),
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = clientName,
                    onValueChange = { clientName = it },
                    label = { Text("Nom & Prénom du Client") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00FFF5),
                        focusedLabelColor = Color(0xFF00FFF5),
                        unfocusedBorderColor = Color(0x44FFFFFF)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = clientPhone,
                    onValueChange = { clientPhone = it },
                    label = { Text("Téléphone Mobile") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00FFF5),
                        focusedLabelColor = Color(0xFF00FFF5),
                        unfocusedBorderColor = Color(0x44FFFFFF)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = daysCount,
                    onValueChange = { daysCount = it },
                    label = { Text("Nombre de Jours Prévus") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00FFF5),
                        focusedLabelColor = Color(0xFF00FFF5),
                        unfocusedBorderColor = Color(0x44FFFFFF)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                if (errorText != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = errorText!!, color = Color(0xFFFF3366), fontSize = 11.sp)
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        val days = daysCount.toIntOrNull()
                        if (clientName.isBlank() || clientPhone.isBlank()) {
                            errorText = "Veuillez remplir le nom et le contact"
                        } else if (days == null || days <= 0) {
                            errorText = "Durée de location invalide"
                        } else {
                            onConfirm(clientName, days)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FFF5)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "Valider le Contrat de Prêt",
                        color = Color(0xFF05050A),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
fun TrialRequestDialog(
    occasion: VehiculeOccasion,
    onDismiss: () -> Unit,
    onConfirm: (client: String, tel: String, creneau: String) -> Unit
) {
    var clientName by remember { mutableStateOf("") }
    var clientTel by remember { mutableStateOf("") }
    var selectedSlot by remember { mutableStateOf("Aujourd'hui à 15h00") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = Color(0xFF0F1424),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF00FFF5)),
            modifier = Modifier.padding(8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Planification Essai Client",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    IconButton(onClick = onDismiss, modifier = Modifier.size(48.dp)) {
                        Icon(imageVector = Icons.Rounded.Close, contentDescription = "Fermer", tint = Color.LightGray)
                    }
                }

                Text(
                    text = occasion.nomMarqueModele,
                    color = Color(0xFF00FF88),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = clientName,
                    onValueChange = { clientName = it },
                    label = { Text("Nom du Prospect") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00FFF5),
                        focusedLabelColor = Color(0xFF00FFF5),
                        unfocusedBorderColor = Color(0x44FFFFFF)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = clientTel,
                    onValueChange = { clientTel = it },
                    label = { Text("Numéro de Téléphone") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00FFF5),
                        focusedLabelColor = Color(0xFF00FFF5),
                        unfocusedBorderColor = Color(0x44FFFFFF)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Créneau d'Essai Rapide :", color = Color.LightGray, fontSize = 11.sp)
                Spacer(modifier = Modifier.height(6.dp))

                val slots = listOf("Aujourd'hui 15h00", "Aujourd'hui 17h30", "Demain 10h00")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    slots.forEach { slot ->
                        val isSel = selectedSlot == slot
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSel) Color(0x3300FFF5) else Color(0x11FFFFFF),
                            border = androidx.compose.foundation.BorderStroke(1.dp, if (isSel) Color(0xFF00FFF5) else Color(0x22FFFFFF)),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selectedSlot = slot }
                        ) {
                            Text(
                                text = slot,
                                color = if (isSel) Color(0xFF00FFF5) else Color.LightGray,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                if (errorMsg != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = errorMsg!!, color = Color(0xFFFF3366), fontSize = 11.sp)
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        if (clientName.isBlank() || clientTel.isBlank()) {
                            errorMsg = "Veuillez saisir le nom et le contact"
                        } else {
                            onConfirm(clientName, clientTel, selectedSlot)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FFF5)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "Confirmer l'Essai Route",
                        color = Color(0xFF05050A),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
fun TradeInDialog(
    targetOccasion: VehiculeOccasion,
    onDismiss: () -> Unit,
    onCalculate: (immat: String, km: String, repriseEstimee: Double) -> Unit
) {
    var immatClient by remember { mutableStateOf("") }
    var kmClient by remember { mutableStateOf("") }
    var anneeClient by remember { mutableStateOf("2017") }
    var estimatedValue by remember { mutableStateOf(5800.0) }
    var errorText by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = Color(0xFF0F1424),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFF00FF)),
            modifier = Modifier.padding(8.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Simulation Reprise Atelier",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    IconButton(onClick = onDismiss, modifier = Modifier.size(48.dp)) {
                        Icon(imageVector = Icons.Rounded.Close, contentDescription = "Fermer", tint = Color.LightGray)
                    }
                }

                Text(
                    text = "Cible : ${targetOccasion.nomMarqueModele}",
                    color = Color(0xFFFF00FF),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = immatClient,
                    onValueChange = { immatClient = it.uppercase() },
                    label = { Text("Immatriculation de l'ancien véhicule") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFF00FF),
                        focusedLabelColor = Color(0xFFFF00FF),
                        unfocusedBorderColor = Color(0x44FFFFFF)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = kmClient,
                        onValueChange = {
                            kmClient = it
                            val k = it.toIntOrNull() ?: 100000
                            estimatedValue = (12000.0 - (k * 0.05)).coerceAtLeast(1500.0)
                        },
                        label = { Text("Kilométrage") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFFF00FF),
                            focusedLabelColor = Color(0xFFFF00FF),
                            unfocusedBorderColor = Color(0x44FFFFFF)
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    OutlinedTextField(
                        value = anneeClient,
                        onValueChange = { anneeClient = it },
                        label = { Text("Année") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFFF00FF),
                            focusedLabelColor = Color(0xFFFF00FF),
                            unfocusedBorderColor = Color(0x44FFFFFF)
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    color = Color(0x22FF00FF),
                    shape = RoundedCornerShape(10.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x55FF00FF)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(text = "Estimation Cote Argus Pro Atelier :", color = Color.LightGray, fontSize = 11.sp)
                        Text(
                            text = "${String.format("%,.0f", estimatedValue)} € TTC",
                            color = Color(0xFF00FF88),
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        val reste = (targetOccasion.prixTTC - estimatedValue).coerceAtLeast(0.0)
                        Text(
                            text = "Apport déduit sur occasion : Reste ${String.format("%,.0f", reste)} €",
                            color = Color.White,
                            fontSize = 11.sp
                        )
                    }
                }

                if (errorText != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = errorText!!, color = Color(0xFFFF3366), fontSize = 11.sp)
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        if (immatClient.isBlank() || kmClient.isBlank()) {
                            errorText = "Indiquez l'immatriculation et le kilométrage"
                        } else {
                            onCalculate(immatClient, kmClient, estimatedValue)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF00FF)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = "Intégrer Reprise au Dossier",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
