package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mytok.app.data.AppViewModel
import com.mytok.app.data.Client
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.theme.AppTheme

@Composable
fun ClientListScreen(viewModel: AppViewModel, onNavigateToOR: (String) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val clients by viewModel.clients.collectAsState()

    val filteredClients = clients.filter {
        it.name.contains(searchQuery, ignoreCase = true) || 
        it.vehiclePlate.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        containerColor = Color(0xFF05050A),
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Handle Add Client */ },
                containerColor = Color(0xFF00FFF5)
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Ajouter", tint = Color.Black)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("BASE CLIENTS", style = MaterialTheme.typography.titleLarge, color = Color.White, fontWeight = FontWeight.Bold)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Rechercher immatriculation...", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = Color.Cyan) },
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.Gray)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredClients) {
                    ClientItem(it, onNavigateToOR)
                }
            }
        }
    }
}

@Composable
fun ClientItem(client: Client, onClick: (String) -> Unit) {
    GlassCard(modifier = Modifier.fillMaxWidth().background(Color(0x1AFFFFFF))) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.DirectionsCar, contentDescription = null, tint = Color.Cyan, modifier = Modifier.size(40.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(client.name, color = Color.White, fontWeight = FontWeight.Bold)
                Text("Immat: ${client.vehiclePlate} | VIN: ${client.vin}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Button(onClick = { onClick(client.id) }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9D00FF))) {
                Text("OR")
            }
        }
    }
}