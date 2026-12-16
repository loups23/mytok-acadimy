package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.mytok.app.ui.theme.*
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton

@Composable
fun DashboardScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF05050A)).padding(16.dp)) {
        Text("VUE D'ENSEMBLE ATELIER", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            KPICard("OR EN COURS", "12", Color(0xFF00FFF5))
            KPICard("DISPO PONTS", "3/5", Color(0xFFFF00FF))
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Text("ALERTES CT URGENTES", color = Color.White, fontWeight = FontWeight.SemiBold)
            Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = Color(0xFFFF3366))
        }

        LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f).padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(3) { index ->
                GlassCard {
                    Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text("AB-123-CD", color = Color.White, fontWeight = FontWeight.Bold)
                            Text("Prochain CT : 20/12/2026", color = Color(0xFF8C9BB5), fontSize = 12.sp)
                        }
                        NeonButton(text = "CONTACTER", onClick = { }, color = Color(0xFFFF3366))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Modifier.weight(1f).then(Modifier).let {
                NeonButton(text = "PLANNING", icon = Icons.Rounded.CalendarMonth, onClick = { navController.navigate("planning") }, color = Color(0xFF00FFF5))
            }
            Modifier.weight(1f).then(Modifier).let {
                NeonButton(text = "CRÉER OR", icon = Icons.Rounded.Build, onClick = { navController.navigate("or_create") }, color = Color(0xFF9D00FF))
            }
        }
    }
}

@Composable
fun KPICard(label: String, value: String, color: Color) {
    Box(modifier = Modifier.width(160.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFF0D0F1D)).padding(16.dp)) {
        Column {
            Text(label, color = Color(0xFF8C9BB5), fontSize = 10.sp, textDecoration = null)
            Text(value, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            Box(modifier = Modifier.fillMaxWidth().height(2.dp).background(Brush.horizontalGradient(listOf(color, Color.Transparent))))
        }
    }
}