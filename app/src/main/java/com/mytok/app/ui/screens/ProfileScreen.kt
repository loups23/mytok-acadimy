package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mytok.app.ui.theme.AppTheme

@Composable
fun ProfileScreen(onDeleteAccount: () -> Unit, onNavigatePrivacy: () -> Unit) {
    val scrollState = rememberScrollState()
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Supprimer mon compte") },
            text = { Text("Cette action est irréversible. Voulez-vous vraiment supprimer votre compte ?") },
            confirmButton = {
                TextButton(onClick = { onDeleteAccount(); showDialog = false }) { Text("Supprimer", color = Color.Red) }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Annuler") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF08080c))
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Text("Mon Profil", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 24.dp))

        Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF16162a))) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Statistiques de progression", color = Color(0xFF00fff5), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Modules terminés: 12", color = Color(0xFFb3b8d0))
                Text("Certifications obtenues: 2", color = Color(0xFFb3b8d0))
            }
        }

        Text("Badges", color = Color.White, modifier = Modifier.padding(vertical = 8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(bottom = 24.dp)) {
            repeat(3) { Surface(modifier = Modifier.size(60.dp), color = Color(0xFF9d00ff), shape = MaterialTheme.shapes.medium) {} }
        }

        Button(
            onClick = onNavigatePrivacy,
            modifier = Modifier.fillMaxWidth().sizeIn(minHeight = 48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16162a))
        ) {
            Icon(Icons.Rounded.Security, contentDescription = null, tint = Color(0xFF00fff5))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Politique de confidentialité")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { showDialog = true },
            modifier = Modifier.fillMaxWidth().sizeIn(minHeight = 48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF330033))
        ) {
            Icon(Icons.Rounded.Delete, contentDescription = null, tint = Color(0xFFFF00FF))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Supprimer mon compte", color = Color(0xFFFF00FF))
        }
    }
}