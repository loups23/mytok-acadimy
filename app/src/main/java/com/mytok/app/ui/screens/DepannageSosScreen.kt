package com.mytok.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddAlert
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Emergency
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Navigation
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mytok.app.data.AppViewModel
import com.mytok.app.data.DepannageMission
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DepannageSosScreen(
    viewModel: AppViewModel,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val depannageMissions by viewModel.depannageMissions.collectAsState()
    var selectedTabIndex by remember { mutableStateOf(0) }

    var clientNom by remember { mutableStateOf("") }
    var telephone by remember { mutableStateOf("") }
    var vehiculeInfo by remember { mutableStateOf("") }
    var immatriculation by remember { mutableStateOf("") }
    var lieuPanne by remember { mutableStateOf("") }
    var distanceKmText by remember { mutableStateOf("12") }
    var motifPanne by remember { mutableStateOf("Panne moteur / Voyant rouge") }
    var isUrgenceAbsolue by remember { mutableStateOf(false) }
    var isSubmitting by remember { mutableStateOf(false) }
    var motifDropdownExpanded by remember { mutableStateOf(false) }

    val motifsList = listOf(
        "Panne moteur / Voyant rouge",
        "Batterie à plat / Démarrage impossible",
        "Crevaison multiple sans roue de secours",
        "Erreur de carburant",
        "Accident de la route / Roulage impossible",
        "Boîte de vitesse bloquée / Embrayage HS"
    )

    val basePrice = 89.0
    val perKmRate = 2.40
    val parsedKm = distanceKmText.toDoubleOrNull() ?: 0.0
    val estimatedCost = basePrice + (parsedKm * perKmRate) + (if (isUrgenceAbsolue) 45.0 else 0.0)

    val neonCyan = Color(0xFF00FFF5)
    val neonMagenta = Color(0xFFFF00FF)
    val neonPurple = Color(0xFF9D00FF)
    val neonRed = Color(0xFFFF3366)
    val neonGreen = Color(0xFF00FF88)
    val bgBase = Color(0xFF05050A)

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        containerColor = bgBase,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xE605050A))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowBack,
                            contentDescription = "Retour",
                            tint = neonCyan
                        )
                    }
                    AsyncImage(
                        model = "https://base44.app/api/apps/6a73dafbd70e4f1d49e770b7/files/mp/public/6a73dafbd70e4f1d49e770b7/815f38b222d3e4b535b7ede1d5fcf891_icon.png",
                        contentDescription = "DMS SOS Icon",
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, neonCyan, RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Column {
                        Text(
                            text = "DÉPANNAGE SOS 24/7",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "CAMIONNETTE & REMORQUAGE EXPRESS",
                            color = neonMagenta,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }
                IconButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:0800998877")
                        }
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0x33FF3366), CircleShape)
                        .border(1.dp, neonRed, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Phone,
                        contentDescription = "SOS Direct Hotline",
                        tint = neonRed
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            TabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = Color(0xFF0C0E1A),
                contentColor = neonCyan,
                indicator = {
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(it[selectedTabIndex]),
                        color = neonCyan
                    )
                }
            ) {
                Tab(
                    selected = selectedTabIndex == 0,
                    onClick = { selectedTabIndex = 0 },
                    modifier = Modifier.height(48.dp),
                    text = {
                        Text(
                            text = "INTERVENTIONS (${depannageMissions.size})",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (selectedTabIndex == 0) neonCyan else Color(0xFF8B98B5)
                        )
                    }
                )
                Tab(
                    selected = selectedTabIndex == 1,
                    onClick = { selectedTabIndex = 1 },
                    modifier = Modifier.height(48.dp),
                    text = {
                        Text(
                            text = "NOUVEAU DÉPANNAGE",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (selectedTabIndex == 1) neonCyan else Color(0xFF8B98B5)
                        )
                    }
                )
            }

            if (selectedTabIndex == 0) {
                if (depannageMissions.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Emergency,
                                contentDescription = null,
                                tint = Color(0xFF8B98B5),
                                modifier = Modifier.size(64.dp)
                            )
                            Text(
                                text = "Aucune mission de dépannage en cours",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Toutes les camionnettes atelier et remorqueuses sont au garage.",
                                color = Color(0xFF8B98B5),
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            NeonButton(
                                text = "DÉCLARER UNE URGENCE",
                                onClick = { selectedTabIndex = 1 },
                                modifier = Modifier.height(48.dp)
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            GlassCard(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(
                                            text = "FLOTTE INTERVENTION ATELIER",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "2 Dépanneuses nacelles & 1 Camionnette outillage prêtes",
                                            fontSize = 11.sp,
                                            color = neonGreen
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.Rounded.Build,
                                        contentDescription = null,
                                        tint = neonCyan,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }

                        items(depannageMissions, key = { it.id }) {
                            MissionCardItem(
                                mission = it,
                                onCallClient = {
                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:${it.clientTelephone}")
                                    }
                                    context.startActivity(intent)
                                },
                                onUpdateStatus = { nextStatus ->
                                    viewModel.updateDepannageStatus(it.id, nextStatus)
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Statut mission : $nextStatus")
                                    }
                                }
                            )
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Emergency,
                                        contentDescription = null,
                                        tint = neonRed,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Text(
                                        text = "DÉCLARATION REMORQUAGE EXPRESS",
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "La camionnette atelier est affectée dès validation avec le technicien d'astreinte.",
                                    color = Color(0xFF8B98B5),
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }

                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                OutlinedTextField(
                                    value = clientNom,
                                    onValueChange = { clientNom = it },
                                    label = { Text("Nom du client", color = Color(0xFFA4B3D6)) },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        focusedBorderColor = neonCyan,
                                        unfocusedBorderColor = Color(0x3300FFF5)
                                    )
                                )

                                OutlinedTextField(
                                    value = telephone,
                                    onValueChange = { telephone = it },
                                    label = { Text("Téléphone du client", color = Color(0xFFA4B3D6)) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        focusedBorderColor = neonCyan,
                                        unfocusedBorderColor = Color(0x3300FFF5)
                                    )
                                )

                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    OutlinedTextField(
                                        value = vehiculeInfo,
                                        onValueChange = { vehiculeInfo = it },
                                        label = { Text("Marque / Modèle", color = Color(0xFFA4B3D6)) },
                                        singleLine = true,
                                        modifier = Modifier.weight(1.2f),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedTextColor = Color.White,
                                            unfocusedTextColor = Color.White,
                                            focusedBorderColor = neonCyan,
                                            unfocusedBorderColor = Color(0x3300FFF5)
                                        )
                                    )
                                    OutlinedTextField(
                                        value = immatriculation,
                                        onValueChange = { immatriculation = it.uppercase() },
                                        label = { Text("Immat", color = Color(0xFFA4B3D6)) },
                                        singleLine = true,
                                        modifier = Modifier.weight(0.8f),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedTextColor = Color.White,
                                            unfocusedTextColor = Color.White,
                                            focusedBorderColor = neonCyan,
                                            unfocusedBorderColor = Color(0x3300FFF5)
                                        )
                                    )
                                }

                                OutlinedTextField(
                                    value = lieuPanne,
                                    onValueChange = { lieuPanne = it },
                                    label = { Text("Lieu exact ou repère GPS", color = Color(0xFFA4B3D6)) },
                                    singleLine = true,
                                    leadingIcon = {
                                        Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = neonRed)
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        focusedBorderColor = neonCyan,
                                        unfocusedBorderColor = Color(0x3300FFF5)
                                    )
                                )

                                ExposedDropdownMenuBox(
                                    expanded = motifDropdownExpanded,
                                    onExpandedChange = { motifDropdownExpanded = !motifDropdownExpanded },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    OutlinedTextField(
                                        value = motifPanne,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Motif d'intervention", color = Color(0xFFA4B3D6)) },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = motifDropdownExpanded) },
                                        modifier = Modifier
                                            .menuAnchor()
                                            .fillMaxWidth(),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedTextColor = Color.White,
                                            unfocusedTextColor = Color.White,
                                            focusedBorderColor = neonCyan,
                                            unfocusedBorderColor = Color(0x3300FFF5)
                                        )
                                    )
                                    ExposedDropdownMenu(
                                        expanded = motifDropdownExpanded,
                                        onDismissRequest = { motifDropdownExpanded = false },
                                        modifier = Modifier.background(Color(0xFF0F1424))
                                    ) {
                                        motifsList.forEach { option ->
                                            DropdownMenuItem(
                                                text = { Text(option, color = Color.White, fontSize = 13.sp) },
                                                onClick = {
                                                    motifPanne = option
                                                    motifDropdownExpanded = false
                                                }
                                            )
                                        }
                                    }
                                }

                                OutlinedTextField(
                                    value = distanceKmText,
                                    onValueChange = { distanceKmText = it },
                                    label = { Text("Distance estimée du garage (KM)", color = Color(0xFFA4B3D6)) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    leadingIcon = {
                                        Icon(Icons.Rounded.Speed, contentDescription = null, tint = neonCyan)
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = Color.White,
                                        unfocusedTextColor = Color.White,
                                        focusedBorderColor = neonCyan,
                                        unfocusedBorderColor = Color(0x3300FFF5)
                                    )
                                )

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                    .background(if (isUrgenceAbsolue) Color(0x22FF3366) else Color(0x11FFFFFF))
                                    .border(1.dp, if (isUrgenceAbsolue) neonRed else Color(0x22FFFFFF), RoundedCornerShape(12.dp))
                                    .clickable { isUrgenceAbsolue = !isUrgenceAbsolue }
                                    .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Priorité Urgence Immédiate / Autoroute",
                                            color = if (isUrgenceAbsolue) neonRed else Color.White,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Départ sous 10 min, gyrophare prioritaire (+45,00 €)",
                                            color = Color(0xFF8B98B5),
                                            fontSize = 11.sp
                                        )
                                    }
                                    Icon(
                                        imageVector = if (isUrgenceAbsolue) Icons.Rounded.CheckCircle else Icons.Rounded.Warning,
                                        contentDescription = null,
                                        tint = if (isUrgenceAbsolue) neonRed else Color(0xFF8B98B5),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Forfait de prise en charge :",
                                        color = Color(0xFF8B98B5),
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = String.format("%.2f €", basePrice),
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Frais kilométriques (${parsedKm} km à 2,40 €/km) :",
                                        color = Color(0xFF8B98B5),
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = String.format("%.2f €", parsedKm * perKmRate),
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                if (isUrgenceAbsolue) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = "Majoration Urgence / Nuit 24h :",
                                            color = neonRed,
                                            fontSize = 13.sp
                                        )
                                        Text(
                                            text = "+45,00 €",
                                            color = neonRed,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(Color(0x3300FFF5))
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "TOTAL ESTIMÉ REMORQUAGE :",
                                        color = neonCyan,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                    Text(
                                        text = String.format("%.2f € TTC", estimatedCost),
                                        color = neonCyan,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                }
                            }
                        }
                    }

                    item {
                        NeonButton(
                            text = if (isSubmitting) "DÉPÊCHE EN COURS..." else "LANCER L'INTERVENTION SOS",
                            onClick = {
                                if (clientNom.isBlank() || telephone.isBlank() || lieuPanne.isBlank()) {
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Veuillez renseigner le nom, téléphone et le lieu")
                                    }
                                    return@NeonButton
                                }
                                isSubmitting = true
                                viewModel.creerMissionDepannage(
                                    clientNom = clientNom,
                                    telephone = telephone,
                                    vehicule = if (vehiculeInfo.isBlank()) "Véhicule client" else "$vehiculeInfo ($immatriculation)",
                                    lieu = lieuPanne,
                                    motif = motifPanne,
                                    distanceKm = parsedKm,
                                    coutEstime = estimatedCost,
                                    isUrgence = isUrgenceAbsolue
                                )
                                isSubmitting = false
                                selectedTabIndex = 0
                                scope.launch {
                                    snackbarHostState.showSnackbar("Camionnette SOS dépêchée avec succès !")
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MissionCardItem(
    mission: DepannageMission,
    onCallClient: () -> Unit,
    onUpdateStatus: (String) -> Unit
) {
    val neonCyan = Color(0xFF00FFF5)
    val neonMagenta = Color(0xFFFF00FF)
    val neonGreen = Color(0xFF00FF88)
    val neonOrange = Color(0xFFFFAA00)
    val neonRed = Color(0xFFFF3366)

    val (statusColor, statusBg) = when (mission.statut) {
        "En route" -> neonCyan to Color(0x2200FFF5)
        "Sur place" -> neonOrange to Color(0x22FFAA00)
        "Véhicule remorqué à l'atelier" -> neonGreen to Color(0x2200FF88)
        else -> Color.White to Color(0x22FFFFFF)
    }

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(statusColor, CircleShape)
                    )
                    Text(
                        text = mission.id,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .background(statusBg, RoundedCornerShape(8.dp))
                        .border(1.dp, statusColor, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = mission.statut.uppercase(),
                        color = statusColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AsyncImage(
                    model = mission.camionnetteImage,
                    contentDescription = "Camionnette dépanneuse SOS",
                    modifier = Modifier
                        .size(90.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, Color(0x3300FFF5), RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = mission.clientNom,
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = mission.vehicule,
                        color = neonMagenta,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.LocationOn,
                            contentDescription = null,
                            tint = neonRed,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = mission.lieu,
                            color = Color(0xFFA4B3D6),
                            fontSize = 12.sp,
                            maxLines = 1
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = Color(0xFF8B98B5),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Arrivée : ${mission.heureArriveeEstimee} (~${mission.distanceKm} km)",
                            color = Color(0xFF8B98B5),
                            fontSize = 11.sp
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0x15FFFFFF), RoundedCornerShape(8.dp))
                    .padding(8.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Build, contentDescription = null, tint = neonCyan, modifier = Modifier.size(14.dp))
                    Text(
                        text = "Diagnostic : ${mission.motif}",
                        color = Color(0xFFE0E6F8),
                        fontSize = 12.sp
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = String.format("Coût forfait : %.2f €", mission.coutTotal),
                    color = neonCyan,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                IconButton(
                    onClick = onCallClient,
                    modifier = Modifier
                        .size(44.dp)
                        .background(Color(0x2200FF88), RoundedCornerShape(10.dp))
                        .border(1.dp, neonGreen, RoundedCornerShape(10.dp))
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = "Appeler client",
                        tint = neonGreen
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (mission.statut != "En route") {
                    OutlinedButton(
                        onClick = { onUpdateStatus("En route") },
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color(0x3300FFF5))
                    ) {
                        Text("En route", color = Color.White, fontSize = 11.sp)
                    }
                }
                if (mission.statut != "Sur place") {
                    OutlinedButton(
                        onClick = { onUpdateStatus("Sur place") },
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color(0x33FFAA00))
                    ) {
                        Text("Sur place", color = neonOrange, fontSize = 11.sp)
                    }
                }
                if (mission.statut != "Véhicule remorqué à l'atelier") {
                    OutlinedButton(
                        onClick = { onUpdateStatus("Véhicule remorqué à l'atelier") },
                        modifier = Modifier.weight(1f).height(44.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color(0x3300FF88))
                    ) {
                        Text("Remorqué", color = neonGreen, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}
