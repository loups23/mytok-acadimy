package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mytok.app.ui.theme.NeonCyan
import com.mytok.app.ui.theme.NeonMagenta
import com.mytok.app.ui.theme.NeonViolet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailFormationScreen(formationId: String, onBack: () -> Unit, onStartLesson: (String) -> Unit) {
    val modules = listOf("Introduction à la SIA", "Architecture NEXA", "Code Génératif", "Projet de fin")

    Scaffold(
        containerColor = Color(0xFF08080C),
        topBar = {
            TopAppBar(
                title = { Text("Détail de la formation", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "Retour", tint = NeonCyan)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFF0C0C16)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("NEXA 3.3 SIA PRO CODE", color = NeonMagenta, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Maîtriser la nouvelle génération d'IA", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                        Spacer(modifier = Modifier.height(16.dp))
                        LinearProgressIndicator(progress = 0.4f, modifier = Modifier.fillMaxWidth(), color = NeonViolet, trackColor = Color.Gray)
                    }
                }
                Text("Modules", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))
            }
            items(modules) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF121224)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(it, modifier = Modifier.weight(1f), color = Color.White)
                        IconButton(onClick = { onStartLesson(it) }) {
                            Icon(Icons.Rounded.PlayCircle, contentDescription = "Lancer", tint = NeonCyan)
                        }
                    }
                }
            }
        }
    }
}