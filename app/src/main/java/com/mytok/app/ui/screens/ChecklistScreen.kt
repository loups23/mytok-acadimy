package com.mytok.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton

data class CheckItem(val id: Int, val label: String, var isChecked: Boolean = false, var requiresAttention: Boolean = false)

@Composable
fun ChecklistScreen(onNavigateBack: () -> Unit) {
    val items = remember { mutableStateListOf(
        CheckItem(1, "Freins avant"),
        CheckItem(2, "Freins arrière"),
        CheckItem(3, "Pneus AV gauche"),
        CheckItem(4, "Pneus AV droite"),
        CheckItem(5, "Pneus AR gauche"),
        CheckItem(6, "Pneus AR droite"),
        CheckItem(7, "Niveau huile moteur"),
        CheckItem(8, "Niveau liquide refroidissement"),
        CheckItem(9, "Éclairage complet")
    ) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Checklist Multicontrôle", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(items) { item ->
                GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Checkbox(checked = item.isChecked, onCheckedChange = { item.isChecked = it })
                        Text(item.label, modifier = Modifier.weight(1f), color = Color.White)
                        IconButton(onClick = { item.requiresAttention = !item.requiresAttention }) {
                            Icon(
                                imageVector = if (item.requiresAttention) Icons.Rounded.Warning else Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = if (item.requiresAttention) Color(0xFFFF3366) else Color(0xFF00FF88)
                            )
                        }
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        NeonButton(text = "Soumettre au Client", onClick = { onNavigateBack() }, modifier = Modifier.fillMaxWidth())
    }
}