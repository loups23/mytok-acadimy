package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mytok.app.data.AppViewModel
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.theme.AppTheme

@Composable
fun AtelierScreen(viewModel: AppViewModel, onNavigate: (String) -> Unit) {
    val planningItems by viewModel.planningItems.collectAsState()
    
    Scaffold(
        modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing),
        containerColor = Color.Transparent
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Planning Atelier", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { /* Action */ }, modifier = Modifier.size(48.dp)) {
                    Icon(Icons.Rounded.Add, "Ajouter", tint = Color.Cyan)
                }
            }

            if (planningItems.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Aucune charge de travail programmée", color = Color.Gray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(planningItems) { item ->
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.CalendarMonth, null, tint = Color.Cyan, modifier = Modifier.size(24.dp))
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(item.vehiclePlate, style = MaterialTheme.typography.titleMedium, color = Color.White)
                                    Text("Mécanicien: ${item.mechanicName}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                                }
                                Spacer(Modifier.weight(1f))
                                Text(item.status, color = Color.Magenta)
                            }
                        }
                    }
                }
            }
        }
    }
}