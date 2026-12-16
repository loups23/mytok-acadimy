package com.mytok.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mytok.app.data.AppViewModel
import com.mytok.app.ui.components.NeonButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ORScreen(navController: NavController, viewModel: AppViewModel) {
    var vin by remember { mutableStateOf("") }
    var mileage by remember { mutableStateOf("") }
    var laborHours by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
        topBar = {
            TopAppBar(
                title = { Text("Créer OR") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }, modifier = Modifier.size(48.dp)) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "Retour")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(
                value = vin,
                onValueChange = { vin = it },
                label = { Text("Numéro VIN") },
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = mileage,
                onValueChange = { mileage = it },
                label = { Text("Kilométrage") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = laborHours,
                onValueChange = { laborHours = it },
                label = { Text("Heures Main-d'œuvre") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                singleLine = true
            )
            
            if (error != null) {
                Text(text = error!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(vertical = 8.dp))
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                NeonButton(
                    text = "Sauvegarder l'OR",
                    icon = Icons.Rounded.Save,
                    onClick = {
                        if (vin.isBlank() || mileage.isBlank()) {
                            error = "Veuillez remplir les champs obligatoires"
                        } else {
                            isLoading = true
                            // Simulation d'ajout
                            viewModel.addOrdreReparation(vin, mileage.toIntOrNull() ?: 0)
                            navController.popBackStack()
                        }
                    }
                )
            }
        }
    }
}