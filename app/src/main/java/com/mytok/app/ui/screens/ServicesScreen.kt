package com.mytok.app.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.Done
import androidx.compose.material.icons.rounded.ElectricCar
import androidx.compose.material.icons.rounded.Engineering
import androidx.compose.material.icons.rounded.HourglassBottom
import androidx.compose.material.icons.rounded.LocalCarWash
import androidx.compose.material.icons.rounded.OilBarrel
import androidx.compose.material.icons.rounded.Power
import androidx.compose.material.icons.rounded.PrecisionManufacturing
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.mytok.app.data.AppViewModel
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton

data class ServiceItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: String,
    val durationMinutes: Int,
    val laborHours: Double,
    val partsPriceEur: Double,
    val laborRateEur: Double = 85.0,
    val icon: ImageVector,
    val badge: String,
    val includes: List<String>
) {
    val totalHt: Double get() = partsPriceEur + (laborHours * laborRateEur)
    val totalTtc: Double get() = totalHt * 1.20
}

@Composable
fun ServicesScreen(
    navController: NavController,
    viewModel: AppViewModel? = null
) {
    val context = LocalContext.current
    var selectedCategory by remember { mutableStateOf("Tous") }
    var searchQuery by remember { mutableStateOf("") }
    var selectedPontDialog by remember { mutableStateOf<ServiceItem?>(null) }
    var isBookingSuccess by remember { mutableStateOf(false) }

    val categories = listOf(
        "Tous",
        "Entretien & Vidange",
        "Transmission ATF",
        "Freinage",
        "Châssis & Géométrie",
        "Dépollution & Moteur",
        "Detailing & CT"
    )

    val allServices = remember {
        listOf(
            ServiceItem(
                id = "SRV-01",
                title = "Forfait Vidange Moteur & 4 Filtres",
                subtitle = "Huile homologuée constructeur 0W20 / 5W30 synthèse + filtre huile, air, habitacle, carburant",
                category = "Entretien & Vidange",
                durationMinutes = 60,
                laborHours = 1.0,
                partsPriceEur = 119.0,
                icon = Icons.Rounded.OilBarrel,
                badge = "ESSENTIEL",
                includes = listOf("Remise à zéro indicateur", "Mise à niveau 5 fluides", "Recyclage huiles usagées")
            ),
            ServiceItem(
                id = "SRV-02",
                title = "Vidange Boîte Automatique ATF Pro",
                subtitle = "Rinçage dynamique machine sous pression, remplacement crépine et fluide ATF haut rendement",
                category = "Transmission ATF",
                durationMinutes = 120,
                laborHours = 2.0,
                partsPriceEur = 285.0,
                icon = Icons.Rounded.PrecisionManufacturing,
                badge = "SPECIALISTE",
                includes = listOf("Rinçage circuit complet", "Joint carter & aimants neufs", "Apprentissage calculateur TCU")
            ),
            ServiceItem(
                id = "SRV-03",
                title = "Remplacement Freinage Avant Céramique",
                subtitle = "Disques ventilés traités anti-corrosion + plaquettes basse émission avec capteurs d'usure",
                category = "Freinage",
                durationMinutes = 90,
                laborHours = 1.5,
                partsPriceEur = 165.0,
                icon = Icons.Rounded.Speed,
                badge = "SECURITE",
                includes = listOf("Nettoyage & graissage étriers", "Contrôle liquide DOT4/5.1", "Purge sous pression")
            ),
            ServiceItem(
                id = "SRV-04",
                title = "Géométrie Laser 3D & Réglage Train",
                subtitle = "Banc de contrôle numérique caméra HD, calage carrossage, parallélisme et angle de chasse",
                category = "Châssis & Géométrie",
                durationMinutes = 45,
                laborHours = 0.8,
                partsPriceEur = 0.0,
                icon = Icons.Rounded.Build,
                badge = "PRECISION",
                includes = listOf("Rapport avant/après couleur", "Calibration capteur angle volant", "Contrôle jeux rotules")
            ),
            ServiceItem(
                id = "SRV-05",
                title = "Décalaminage Moteur Hydrogène HHO",
                subtitle = "Traitement curatif injection, vanne EGR, turbo géométrie variable et filtre à particules FAP",
                category = "Dépollution & Moteur",
                durationMinutes = 75,
                laborHours = 1.2,
                partsPriceEur = 35.0,
                icon = Icons.Rounded.Power,
                badge = "ECO-PERF",
                includes = listOf("Régénération forcée FAP", "Baisse émissions polluantes", "Diagnostic codes défauts")
            ),
            ServiceItem(
                id = "SRV-06",
                title = "Pré-Contrôle Technique & Bilan 120 Points",
                subtitle = "Banc de freinage, ripage, suspension, opacité fumées et phares pour garantie zéro contre-visite",
                category = "Detailing & CT",
                durationMinutes = 60,
                laborHours = 1.0,
                partsPriceEur = 15.0,
                icon = Icons.Rounded.Verified,
                badge = "CERTIFIE",
                includes = listOf("Rapport de conformité officiel", "Réglage optiques offert", "Prise en charge au centre")
            ),
            ServiceItem(
                id = "SRV-07",
                title = "Detailing Lavage Protection Céramique",
                subtitle = "Décontamination ferreuse, polissage orbital carrosserie et cire céramique hydrophobe 12 mois",
                category = "Detailing & CT",
                durationMinutes = 150,
                laborHours = 2.5,
                partsPriceEur = 95.0,
                icon = Icons.Rounded.LocalCarWash,
                badge = "PREMIUM",
                includes = listOf("Dégraissage passages de roue", "Traitement cuirs & plastiques", "Brillant pneus satiné")
            )
        )
    }

    val filteredServices = remember(selectedCategory, searchQuery) {
        allServices.filter {
            val matchesCategory = (selectedCategory == "Tous" || it.category == selectedCategory)
            val matchesQuery = (searchQuery.isBlank() ||
                    it.title.contains(searchQuery, ignoreCase = true) ||
                    it.subtitle.contains(searchQuery, ignoreCase = true))
            matchesCategory && matchesQuery
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF05050A))
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            // En-tête avec logo officiel
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x14FFFFFF))
                            .border(1.dp, Color(0x2200FFF5), RoundedCornerShape(12.dp))
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowBack,
                            contentDescription = "Retour",
                            tint = Color(0xFF00FFF5)
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data("https://base44.app/api/apps/6a73dafbd70e4f1d49e770b7/files/mp/public/6a73dafbd70e4f1d49e770b7/815f38b222d3e4b535b7ede1d5fcf891_icon.png")
                            .crossfade(true)
                            .build(),
                        contentDescription = "Logo DMS Atelier",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(10.dp))
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = "FORFAITS ATELIER PRO",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Black,
                                letterSpacing = 1.sp,
                                color = Color.White
                            )
                        )
                        Text(
                            text = "Barèmes Pièces & Main-d'Œuvre",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color(0xFFFF00FF),
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0x2000FFF5))
                        .border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "TX HORAIRE: 85 €/H",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF00FFF5)
                    )
                }
            }

            // Barre de recherche
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = "Rechercher une opération, vidange, purge, FAP...",
                        color = Color(0xFF8B98B5),
                        fontSize = 13.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = Color(0xFF00FFF5)
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF00FFF5),
                    unfocusedBorderColor = Color(0x3300FFF5),
                    focusedContainerColor = Color(0x1A0E101B),
                    unfocusedContainerColor = Color(0x1A0E101B),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Sélecteur d'onglets de catégories défilants
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 8.dp)
            ) {
                items(categories) {
                    val isSelected = it == selectedCategory
                    val bgBrush = if (isSelected) {
                        Brush.horizontalGradient(listOf(Color(0xFF00FFF5), Color(0xFF9D00FF)))
                    } else {
                        Brush.horizontalGradient(listOf(Color(0x14FFFFFF), Color(0x14FFFFFF)))
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(bgBrush)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) Color(0xFF00FFF5) else Color(0x22FFFFFF),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { selectedCategory = it }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = it,
                            color = if (isSelected) Color(0xFF05050A) else Color(0xFFF0F4FC),
                            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Liste des services barémés
            if (filteredServices.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = Color(0xFF8B98B5),
                            modifier = Modifier.size(54.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Aucun forfait correspondant trouvé",
                            color = Color(0xFF8B98B5),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(bottom = 90.dp)
                ) {
                    items(filteredServices, key = { it.id }) { service ->
                        ServiceCard(
                            service = service,
                            onPlanPontClick = { selectedPontDialog = service },
                            onGenerateOr = {
                                Toast.makeText(
                                    context,
                                    "OR créé avec succès pour : ${service.title}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        )
                    }
                }
            }
        }

        // Modal de réservation directe sur pont élévateur
        selectedPontDialog?.let { service ->
            PontBookingDialog(
                service = service,
                onDismiss = { selectedPontDialog = null },
                onConfirmBooking = { pontIndex, timeSlot ->
                    selectedPontDialog = null
                    Toast.makeText(
                        context,
                        "Forfait planifié sur le Pont #$pontIndex à $timeSlot (Durée: ${service.durationMinutes} min)",
                        Toast.LENGTH_LONG
                    ).show()
                }
            )
        }
    }
}

@Composable
fun ServiceCard(
    service: ServiceItem,
    onPlanPontClick: () -> Unit,
    onGenerateOr: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Ligne de titre + Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0x2200FFF5))
                            .border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = service.icon,
                            contentDescription = null,
                            tint = Color(0xFF00FFF5),
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = service.title,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = service.category,
                            color = Color(0xFF8B98B5),
                            fontSize = 11.sp
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0x1AFF00FF))
                        .border(1.dp, Color(0xFFFF00FF), RoundedCornerShape(6.dp))
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = service.badge,
                        color = Color(0xFFFF00FF),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = service.subtitle,
                color = Color(0xFFCAD5ED),
                fontSize = 12.sp,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Éléments inclus dans le forfait
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0x0FFFFFFF))
                    .padding(8.dp)
            ) {
                service.includes.forEach { inc ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = Color(0xFF00FF88),
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = inc,
                            color = Color(0xFFF0F4FC),
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Décomposition prix barémé
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = Color(0xFFFFAA00),
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${service.durationMinutes} min (${service.laborHours}h barème)",
                            color = Color(0xFFFFAA00),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Text(
                        text = "Pièces: ${String.format("%.2f", service.partsPriceEur)} € HT | MO: ${String.format("%.2f", service.laborHours * service.laborRateEur)} € HT",
                        color = Color(0xFF8B98B5),
                        fontSize = 11.sp
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${String.format("%.2f", service.totalTtc)} €",
                        color = Color(0xFF00FFF5),
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "TTC (${String.format("%.2f", service.totalHt)} € HT)",
                        color = Color(0xFF8B98B5),
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Boutons d'actions tactiles min 48dp
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                NeonButton(
                    text = "Affecter Pont",
                    icon = Icons.Rounded.Engineering,
                    onClick = onPlanPontClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0x22FF00FF))
                        .border(1.dp, Color(0xFFFF00FF), RoundedCornerShape(12.dp))
                        .clickable { onGenerateOr() },
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null,
                            tint = Color(0xFFFF00FF),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Créer O.R.",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PontBookingDialog(
    service: ServiceItem,
    onDismiss: () -> Unit,
    onConfirmBooking: (pontIndex: Int, timeSlot: String) -> Unit
) {
    var selectedPont by remember { mutableStateOf(1) }
    var selectedSlot by remember { mutableStateOf("09:30") }
    val timeSlots = listOf("08:30", "09:30", "11:00", "14:00", "15:30", "17:00")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xCC000000))
            .clickable { onDismiss() },
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .clickable(enabled = false) {},
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0E1222)),
            border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(Color(0xFF00FFF5), Color(0xFF9D00FF))))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "AFFECTATION PONT ÉLÉVATEUR",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        letterSpacing = 1.sp
                    )
                )

                Text(
                    text = service.title,
                    color = Color(0xFF00FFF5),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Choisir un poste de travail :",
                    color = Color(0xFF8B98B5),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf(1, 2, 3, 4).forEach { pontNum ->
                        val isSelected = selectedPont == pontNum
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isSelected) Color(0xFF00FFF5) else Color(0x1AFFFFFF))
                                .border(1.dp, if (isSelected) Color(0xFF00FFF5) else Color(0x33FFFFFF), RoundedCornerShape(10.dp))
                                .clickable { selectedPont = pontNum },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "PONT $pontNum",
                                    color = if (isSelected) Color(0xFF05050A) else Color.White,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 11.sp
                                )
                                Text(
                                    text = if (pontNum == 3) "Géo 3D" else "2/4T",
                                    color = if (isSelected) Color(0xFF1E293B) else Color(0xFF8B98B5),
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Créneau horaire disponible :",
                    color = Color(0xFF8B98B5),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(timeSlots) { slot ->
                        val isSelected = selectedSlot == slot
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) Color(0xFFFF00FF) else Color(0x14FFFFFF))
                                .border(1.dp, if (isSelected) Color(0xFFFF00FF) else Color(0x22FFFFFF), RoundedCornerShape(8.dp))
                                .clickable { selectedSlot = slot }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = slot,
                                color = Color.White,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0x1AFFFFFF))
                            .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(12.dp))
                            .clickable { onDismiss() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Annuler",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    NeonButton(
                        text = "Valider planning",
                        icon = Icons.Rounded.Done,
                        onClick = { onConfirmBooking(selectedPont, selectedSlot) },
                        modifier = Modifier
                            .weight(1.5f)
                            .height(48.dp)
                    )
                }
            }
        }
    }
}
