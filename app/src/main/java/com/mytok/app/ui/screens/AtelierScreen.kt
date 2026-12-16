package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mytok.app.data.AppViewModel
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton

@Composable
fun AtelierScreen(viewModel: AppViewModel, onNavigateToOR: () -> Unit) {
    val ponts = listOf("Pont 1 - Elevage", "Pont 2 - Vidange", "Pont 3 - Diagnostic")
    val currentORs by viewModel.activeOrders.collectAsState()

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF05050A)).padding(16.dp)) {
        Text("PLANNING ATELIER", style = MaterialTheme.typography.titleLarge, color = Color.White, modifier = Modifier.padding(bottom = 16.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ponts.forEach { pont ->
                GlassCard(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(pont, fontSize = 10.sp, color = Color.Cyan)
                        Text("OCCUPÉ", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Magenta)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("ORDRES DE RÉPARATION", style = MaterialTheme.typography.titleMedium, color = Color.White)
            IconButton(onClick = onNavigateToOR) {
                Icon(Icons.Rounded.Add, contentDescription = "Ajouter", tint = Color.Cyan)
            }
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            items(currentORs) { or ->
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.DirectionsCar, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(or.immatriculation, color = Color.White, fontWeight = FontWeight.Bold)
                            Text("Status: ${or.status}", fontSize = 12.sp, color = Color.Gray)
                        }
                        NeonButton(text = "DÉTAILS", onClick = {}) 
                    }
                }
            }
        }
    }
}