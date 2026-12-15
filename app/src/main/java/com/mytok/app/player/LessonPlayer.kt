package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Formation(val id: String, val title: String, val level: String, val progress: Int)

@Composable
fun CatalogueScreen() {
    var isLoading by remember { mutableStateOf(true) }
    val formations = remember {
        listOf(
            Formation("1", "Introduction SIA", "Débutant", 100),
            Formation("2", "Nexa 2.2 Pro", "Intermédiaire", 45),
            Formation("3", "Codage IA Avancé", "Expert", 0)
        )
    }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(800)
        isLoading = false
    }

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize().background(Color(0xFF08080c)), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = Color(0xFF00FFF5))
        }
    } else {
        Column(modifier = Modifier.fillMaxSize().background(Color(0xFF08080c)).padding(16.dp)) {
            Text("Catalogue des Formations", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
            OutlinedTextField(
                value = "", 
                onValueChange = {}, 
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                label = { Text("Rechercher une formation", color = Color(0xFF9ba3c7)) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = Color(0xFF00FFF5)) },
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF00FFF5), unfocusedBorderColor = Color(0xFF687094))
            )
            LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(formations) {
                    Card(modifier = Modifier.size(160.dp), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF0e0e1a))) {
                        Column(modifier = Modifier.padding(12.dp).fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                            Text(it.title, color = Color.White, fontWeight = FontWeight.Bold)
                            Text(it.level, color = Color(0xFF9d00ff), fontSize = 12.sp)
                            LinearProgressIndicator(progress = it.progress / 100f, modifier = Modifier.fillMaxWidth(), color = Color(0xFF00FFF5))
                        }
                    }
                }
            }
        }
    }
}