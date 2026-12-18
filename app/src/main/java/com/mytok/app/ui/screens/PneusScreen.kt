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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.TireRepair
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton
import kotlinx.coroutines.launch

data class PneuItem(
    val id: String,
    val marque: String,
    val modele: String,
    val dimension: String,
    val saison: String,
    val prixUnitaireTTC: Double,
    val coutMontageEquilibrage: Double = 19.50,
    val stockDisponible: Int,
    val classeEfficaciteCarburant: String,
    val classeAdherencePluie: String,
    val bruitDb: Int,
    val imageUrl: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PneusScreen(
    onNavigateBack: () -> Unit = {},
    onAddToOR: (PneuItem, Int) -> Unit = { _, _ -> }
) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val focusManager = LocalFocusManager.current

    val catalogueComplet = remember {
        listOf(
            PneuItem(
                id = "PN-001",
                marque = "Michelin",
                modele = "Primacy 4+",
                dimension = "205/55 R16 91V",
                saison = "Été",
                prixUnitaireTTC = 89.90,
                stockDisponible = 18,
                classeEfficaciteCarburant = "A",
                classeAdherencePluie = "A",
                bruitDb = 69,
                imageUrl = "https://images.unsplash.com/photo-1578844251758-2f71da64c96f?auto=format&fit=crop&w=600&q=80"
            ),
            PneuItem(
                id = "PN-002",
                marque = "Continental",
                modele = "WinterContact TS 870",
                dimension = "205/55 R16 91H",
                saison = "Hiver",
                prixUnitaireTTC = 98.50,
                stockDisponible = 8,
                classeEfficaciteCarburant = "C",
                classeAdherencePluie = "B",
                bruitDb = 70,
                imageUrl = "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?auto=format&fit=crop&w=600&q=80"
            ),
            PneuItem(
                id = "PN-003",
                marque = "Pirelli",
                modele = "Cinturato All Season SF2",
                dimension = "225/45 R17 94W",
                saison = "4 Saisons",
                prixUnitaireTTC = 114.20,
                stockDisponible = 12,
                classeEfficaciteCarburant = "B",
                classeAdherencePluie = "B",
                bruitDb = 71,
                imageUrl = "https://images.unsplash.com/photo-1580273916550-e323be2ae537?auto=format&fit=crop&w=600&q=80"
            ),
            PneuItem(
                id = "PN-004",
                marque = "Goodyear",
                modele = "Eagle F1 Asymmetric 6",
                dimension = "225/40 R18 92Y",
                saison = "Été",
                prixUnitaireTTC = 129.90,
                stockDisponible = 6,
                classeEfficaciteCarburant = "C",
                classeAdherencePluie = "A",
                bruitDb = 69,
                imageUrl = "https://images.unsplash.com/photo-1617814076367-b759c7d7e738?auto=format&fit=crop&w=600&q=80"
            ),
            PneuItem(
                id = "PN-005",
                marque = "Michelin",
                modele = "CrossClimate 2 SUV",
                dimension = "235/55 R18 104V",
                saison = "4 Saisons",
                prixUnitaireTTC = 158.00,
                stockDisponible = 4,
                classeEfficaciteCarburant = "B",
                classeAdherencePluie = "B",
                bruitDb = 71,
                imageUrl = "https://images.unsplash.com/photo-1563720223185-11003d516935?auto=format&fit=crop&w=600&q=80"
            ),
            PneuItem(
                id = "PN-006",
                marque = "Continental",
                modele = "SportContact 7",
                dimension = "245/40 R19 98Y",
                saison = "Été",
                prixUnitaireTTC = 184.50,
                stockDisponible = 2,
                classeEfficaciteCarburant = "D",
                classeAdherencePluie = "A",
                bruitDb = 72,
                imageUrl = "https://images.unsplash.com/photo-1606577924006-27d39b1f2ae6?auto=format&fit=crop&w=600&q=80"
            )
        )
    }

    var searchDimension by remember { mutableStateOf("") }
    var selectedSaison by remember { mutableStateOf("Toutes") }
    var selectedMarque by remember { mutableStateOf("Toutes") }
    val orPanier = remember { mutableStateListOf<Pair<PneuItem, Int>>() }
    var totalPanierTTC by remember { mutableStateOf(0.0) }

    fun recalculerTotal() {
        totalPanierTTC = orPanier.sumOf { (it.first.prixUnitaireTTC + it.first.coutMontageEquilibrage) * it.second }
    }

    val filteredPneus = catalogueComplet.filter { pneu ->
        val matchSaison = selectedSaison == "Toutes" || pneu.saison.equals(selectedSaison, ignoreCase = true)
        val matchMarque = selectedMarque == "Toutes" || pneu.marque.equals(selectedMarque, ignoreCase = true)
        val matchDimension = searchDimension.isBlank() ||
            pneu.dimension.contains(searchDimension.trim(), ignoreCase = true) ||
            pneu.modele.contains(searchDimension.trim(), ignoreCase = true)
        matchSaison && matchMarque && matchDimension
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        containerColor = Color(0xFF05050A),
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) {
        paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // En-Tête Branding DMS Pro
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF05050A).copy(alpha = 0.95f))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AsyncImage(
                        model = "https://base44.app/api/apps/6a73dafbd70e4f1d49e770b7/files/mp/public/6a73dafbd70e4f1d49e770b7/815f38b222d3e4b535b7ede1d5fcf891_icon.png",
                        contentDescription = "Logo Garage DMS",
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(10.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Column {
                        Text(
                            text = "DMS PNEUMATIQUES",
                            color = Color.White,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "CATALOGUE & DISPONIBILITÉS EN DIRECT",
                            color = Color(0xFFFF00FF),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.2.sp
                        )
                    }
                }

                BadgedBox(
                    badge = {
                        if (orPanier.isNotEmpty()) {
                            Badge(
                                containerColor = Color(0xFF00FFF5),
                                contentColor = Color(0xFF05050A)
                            ) {
                                Text(orPanier.sumOf { it.second }.toString(), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF121422))
                            .border(1.dp, Color(0xFF00FFF5).copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                            .clickable {
                                if (orPanier.isNotEmpty()) {
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Panier OR : ${orPanier.sumOf { it.second }} pneus (Total: ${String.format("%.2f", totalPanierTTC)} €)")
                                    }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AddShoppingCart,
                            contentDescription = "Panier Pneus",
                            tint = Color(0xFF00FFF5),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            // Barre de Recherche Dimensions
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                OutlinedTextField(
                    value = searchDimension,
                    onValueChange = { searchDimension = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    placeholder = {
                        Text(
                            "Rechercher dimension (ex: 205/55 R16, 225/45...)",
                            color = Color(0xFF8B98B5),
                            fontSize = 13.sp
                        )
                    },
                    leadingIcon = {
                        Icon(Icons.Rounded.Search, contentDescription = null, tint = Color(0xFF00FFF5))
                    },
                    trailingIcon = {
                        if (searchDimension.isNotEmpty()) {
                            IconButton(
                                onClick = { searchDimension = "" },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(Icons.Rounded.Clear, contentDescription = "Effacer", tint = Color(0xFF8B98B5))
                            }
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF00FFF5),
                        unfocusedBorderColor = Color(0xFF00FFF5).copy(alpha = 0.25f),
                        focusedContainerColor = Color(0xFF0E101B),
                        unfocusedContainerColor = Color(0xFF0E101B),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() })
                )
            }

            // Filtres Saisons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val saisons = listOf("Toutes", "Été", "Hiver", "4 Saisons")
                saisons.forEach { saison ->
                    val isSelected = selectedSaison == saison
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedSaison = saison },
                        color = if (isSelected) Color(0xFF00FFF5) else Color(0xFF141829),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) Color(0xFF00FFF5) else Color.White.copy(alpha = 0.12f)
                        )
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = saison,
                                color = if (isSelected) Color(0xFF05050A) else Color.White,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // Filtres Marques
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val marques = listOf("Toutes", "Michelin", "Continental", "Pirelli", "Goodyear")
                marques.forEach { marque ->
                    val isSelected = selectedMarque == marque
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selectedMarque = marque },
                        color = if (isSelected) Color(0xFFFF00FF).copy(alpha = 0.25f) else Color(0xFF0A0D18),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) Color(0xFFFF00FF) else Color.White.copy(alpha = 0.08f)
                        )
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = marque,
                                color = if (isSelected) Color(0xFFFF00FF) else Color(0xFF8B98B5),
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Corps de la Liste des Pneus
            if (filteredPneus.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = Color(0xFFFF3366).copy(alpha = 0.4f)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.TireRepair,
                                contentDescription = null,
                                tint = Color(0xFFFF3366),
                                modifier = Modifier.size(54.dp)
                            )
                            Text(
                                text = "Aucun pneumatique trouvé",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Modifiez vos critères de recherche (dimension, marque, saison).",
                                color = Color(0xFF8B98B5),
                                fontSize = 13.sp,
                                textAlign = TextAlign.Center
                            )
                            NeonButton(
                                text = "Réinitialiser les filtres",
                                onClick = {
                                    searchDimension = ""
                                    selectedSaison = "Toutes"
                                    selectedMarque = "Toutes"
                                },
                                isPrimary = true,
                                modifier = Modifier.fillMaxWidth(0.8f)
                            )
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(filteredPneus, key = { it.id }) { pneu ->
                        PneuCardItem(
                            pneu = pneu,
                            onAdd = { qte ->
                                val existing = orPanier.indexOfFirst { it.first.id == pneu.id }
                                if (existing >= 0) {
                                    val current = orPanier[existing]
                                    orPanier[existing] = current.copy(second = current.second + qte)
                                } else {
                                    orPanier.add(Pair(pneu, qte))
                                }
                                recalculerTotal()
                                onAddToOR(pneu, qte)
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        "Ajouté à l'OR en cours : $qte x ${pneu.marque} ${pneu.modele}"
                                    )
                                }
                            },
                            onCommanderDirect = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Commande fournisseur envoyée pour 2x ${pneu.marque} (Livraison J+1)")
                                }
                            }
                        )
                    }
                }
            }

            // Récapitulatif Rapide si Pneus dans le Panier
            AnimatedVisibility(visible = orPanier.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF0A0D1A))
                        .border(1.dp, Color(0xFF00FFF5).copy(alpha = 0.3f), RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp)),
                    color = Color(0xFF0E1122)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "PNEUS SÉLECTIONNÉS : ${orPanier.sumOf { it.second }}",
                                color = Color(0xFF00FFF5),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = "${String.format("%.2f", totalPanierTTC)} € TTC (Montage inclus)",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        NeonButton(
                            text = "Valider dans l'OR",
                            onClick = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Pneumatiques et forfaits de pose intégrés dans l'Ordre de Réparation.")
                                    orPanier.clear()
                                    recalculerTotal()
                                }
                            },
                            isPrimary = true
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PneuCardItem(
    pneu: PneuItem,
    onAdd: (Int) -> Unit,
    onCommanderDirect: () -> Unit
) {
    var quantiteSelectionnee by remember { mutableIntStateOf(2) }

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = if (pneu.stockDisponible > 4) Color(0xFF00FFF5).copy(alpha = 0.3f) else Color(0xFFFF9900).copy(alpha = 0.5f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Ligne Titre & Badge Stock
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = pneu.marque.uppercase(),
                            color = Color(0xFF00FFF5),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = when (pneu.saison) {
                                "Hiver" -> Color(0xFF00AAFF).copy(alpha = 0.2f)
                                "Été" -> Color(0xFFFF9900).copy(alpha = 0.2f)
                                else -> Color(0xFF00FF88).copy(alpha = 0.2f)
                            }
                        ) {
                            Text(
                                text = pneu.saison,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                color = when (pneu.saison) {
                                    "Hiver" -> Color(0xFF88CCFF)
                                    "Été" -> Color(0xFFFFBB55)
                                    else -> Color(0xFF00FF88)
                                },
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Text(
                        text = pneu.modele,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Badge Stock
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (pneu.stockDisponible > 0) Color(0xFF00FF88).copy(alpha = 0.12f) else Color(0xFFFF3366).copy(alpha = 0.12f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (pneu.stockDisponible > 0) Color(0xFF00FF88) else Color(0xFFFF3366)
                    )
                ) {
                    Text(
                        text = if (pneu.stockDisponible > 0) "${pneu.stockDisponible} en stock" else "Sur commande",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = if (pneu.stockDisponible > 0) Color(0xFF00FF88) else Color(0xFFFF3366),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Visualisation : Photo et Dimension
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = pneu.imageUrl,
                    contentDescription = "Pneu ${pneu.marque}",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = pneu.dimension,
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${String.format("%.2f", pneu.prixUnitaireTTC)} € TTC / unité",
                        color = Color(0xFF00FFF5),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "+ Montage/Équilibrage : ${String.format("%.2f", pneu.coutMontageEquilibrage)} €",
                        color = Color(0xFF8B98B5),
                        fontSize = 11.sp
                    )
                }
            }

            // Étiquettes Européennes Éco (Pluie, Carburant, Bruit)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF050711), RoundedCornerShape(10.dp))
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                EcoIndicator(icon = Icons.Rounded.Eco, label = "Conso", value = pneu.classeEfficaciteCarburant)
                EcoIndicator(icon = Icons.Rounded.WaterDrop, label = "Pluie", value = pneu.classeAdherencePluie)
                EcoIndicator(icon = Icons.Rounded.VolumeUp, label = "Bruit", value = "${pneu.bruitDb} dB")
            }

            // Sélecteur Quantité & Boutons d'Action 48dp
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Sélecteur 2 ou 4 Pneus
                Row(
                    modifier = Modifier
                        .height(48.dp)
                        .background(Color(0xFF14182B), RoundedCornerShape(12.dp))
                        .border(1.dp, Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 44.dp, height = 48.dp)
                            .clip(RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp))
                            .background(if (quantiteSelectionnee == 2) Color(0xFF00FFF5) else Color.Transparent)
                            .clickable { quantiteSelectionnee = 2 },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "x2",
                            color = if (quantiteSelectionnee == 2) Color(0xFF05050A) else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(width = 44.dp, height = 48.dp)
                            .clip(RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp))
                            .background(if (quantiteSelectionnee == 4) Color(0xFF00FFF5) else Color.Transparent)
                            .clickable { quantiteSelectionnee = 4 },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "x4",
                            color = if (quantiteSelectionnee == 4) Color(0xFF05050A) else Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }

                // Bouton Ajouter à l'OR
                Box(modifier = Modifier.weight(1f)) {
                    NeonButton(
                        text = "Ajouter à l'OR ($quantiteSelectionnee)",
                        onClick = { onAdd(quantiteSelectionnee) },
                        isPrimary = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    )
                }

                // Bouton Commande Directe Fournisseur
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFF00FF).copy(alpha = 0.15f))
                        .border(1.dp, Color(0xFFFF00FF), RoundedCornerShape(12.dp))
                        .clickable { onCommanderDirect() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalShipping,
                        contentDescription = "Commander au fournisseur",
                        tint = Color(0xFFFF00FF),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun EcoIndicator(icon: ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Icon(imageVector = icon, contentDescription = null, tint = Color(0xFF00FFF5), modifier = Modifier.size(16.dp))
        Text(text = "$label: ", color = Color(0xFF8B98B5), fontSize = 11.sp)
        Text(text = value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
    }
}
