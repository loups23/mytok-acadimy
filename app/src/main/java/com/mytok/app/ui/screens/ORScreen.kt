package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mytok.app.data.AppViewModel
import com.mytok.app.ui.theme.AppTheme
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ORScreen(viewModel: AppViewModel = viewModel(), onNavigateBack: () -> Unit) {
    var selectedParts by remember { mutableStateOf(listOf<Pair<String, Double>>()) }
    var laborHours by remember { mutableStateOf(0.0) }
    val hourlyRate = 85.0
    val partsTotal = selectedParts.sumOf { it.second }
    val laborTotal = laborHours * hourlyRate
    val grandTotal = partsTotal + laborTotal

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nouvel Ordre de Réparation", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Rounded.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("Détails des Travaux", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(8.dp))
            }
            items(selectedParts) { part ->
                Row(modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.shapes.medium).padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(part.first)
                    Text("${part.second} €", fontWeight = FontWeight.Bold)
                }
            }
            item {
                Button(onClick = { selectedParts = selectedParts + ("Filtre Huile" to 25.0) }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Rounded.Add, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Ajouter Pièce")
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value = laborHours.toString(), onValueChange = { laborHours = it.toDoubleOrNull() ?: 0.0 }, label = { Text("Heures de Main-d'œuvre") }, modifier = Modifier.fillMaxWidth())
            }
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Total HT: ${String.format("%.2f", grandTotal)} €", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }
    }
}