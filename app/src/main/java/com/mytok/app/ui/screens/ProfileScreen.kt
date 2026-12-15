package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen() {
    val neonMagenta = Color(0xFFFF00FF)
    val neonViolet = Color(0xFF9D00FF)
    val neonCyan = Color(0xFF00FFF5)
    val bgColor = Color(0xFF08080C)

    Column(modifier = Modifier.fillMaxSize().background(bgColor).padding(16.dp)) {
        Text("PROFIL SIA", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 24.dp))

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 32.dp)) {
            Box(modifier = Modifier.size(80.dp).clip(CircleShape).background(Brush.linearGradient(listOf(neonMagenta, neonViolet))), contentAlignment = Alignment.Center) {
                Icon(Icons.Rounded.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("Apprenant MyTok", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Expert SIA en devenir", color = neonCyan, fontSize = 14.sp)
            }
        }

        Text("PROGRESSION ÉCOSYSTÈME", color = neonViolet, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
        
        Card(modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF121224)), shape = RoundedCornerShape(16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Nexa 3.3 SIA Pro Code", color = Color.White)
                LinearProgressIndicator(progress = { 0.75f }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), color = neonCyan)
                Text("75% achevé", color = Color.Gray, fontSize = 12.sp)
            }
        }

        Text("BADGES & CERTIFICATS", color = neonViolet, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
        
        LazyColumn(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(2) {
                Row(modifier = Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = neonMagenta)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(if (it == 0) "Certifié Studio IA" else "Maître Nexa 2.2", color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("Obtenu le 12/10/2023", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}