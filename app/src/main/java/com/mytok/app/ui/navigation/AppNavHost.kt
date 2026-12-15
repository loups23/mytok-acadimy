package com.mytok.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen(onLogout: () -> Unit) {
    val uriHandler = LocalUriHandler.current
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Rounded.AccountCircle,
            contentDescription = null,
            modifier = Modifier.size(96.dp),
            tint = Color(0xFF00FFF5)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Apprenant SIA",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "À propos de MyToK Academy",
            style = MaterialTheme.typography.titleMedium,
            color = Color(0xFF9D00FF),
            modifier = Modifier.align(Alignment.Start)
        )
        
        Text(
            text = "MyToK Academy traite vos données de progression pour personnaliser votre parcours d'ingénierie IA. Aucune donnée n'est partagée sans votre accord.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFFE0E0E0),
            modifier = Modifier.padding(top = 8.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = { uriHandler.openUri("https://mytok-webapp-ai.com/privacy") },
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(minHeight = 48.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF00FFF5))
        ) {
            Icon(Icons.Rounded.Lock, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Politique de confidentialité")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onLogout() },
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(minHeight = 48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF00FF))
        ) {
            Icon(Icons.Rounded.DeleteForever, contentDescription = null, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Supprimer mon compte", fontWeight = FontWeight.Bold)
        }
    }
}