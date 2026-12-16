package com.mytok.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.mytok.app.data.ChecklistPoint
import com.mytok.app.ui.components.GlassCard

@Composable
fun ChecklistScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var points by remember { mutableStateOf(listOf(
        ChecklistPoint("Freins", false),
        ChecklistPoint("Pneus", false),
        ChecklistPoint("Niveaux", false),
        ChecklistPoint("Éclairage", false)
    )) }

    var showRationale by remember { mutableStateOf(false) }
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            // Action de scan camera ici
        }
    }

    Scaffold(
        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
        topBar = { SmallTopAppBar(title = { Text("Checklist Contrôle") }) }
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            item {
                Button(
                    onClick = {
                        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                            // Lancer caméra
                        } else {
                            showRationale = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Icon(Icons.Rounded.CameraAlt, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Scanner pièce")
                }
                Spacer(Modifier.height(16.dp))
            }

            items(points) { point ->
                GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.heightIn(min = 48.dp)) {
                        Checkbox(
                            checked = point.checked,
                            onCheckedChange = { isChecked ->
                                points = points.map { if (it.name == point.name) it.copy(checked = isChecked) else it }
                            },
                            modifier = Modifier.size(48.dp)
                        )
                        Text(point.name, modifier = Modifier.padding(start = 8.dp))
                    }
                }
            }
        }

        if (showRationale) {
            AlertDialog(
                onDismissRequest = { showRationale = false },
                title = { Text("Permission requise") },
                text = { Text("L'accès à la caméra est nécessaire pour scanner l'état des composants du véhicule.") },
                confirmButton = {
                    TextButton(onClick = { showRationale = false; cameraLauncher.launch(Manifest.permission.CAMERA) }, modifier = Modifier.heightIn(min = 48.dp)) {
                        Text("Autoriser")
                    }
                },
                icon = { Icon(Icons.Rounded.Warning, null) }
            )
        }
    }
}