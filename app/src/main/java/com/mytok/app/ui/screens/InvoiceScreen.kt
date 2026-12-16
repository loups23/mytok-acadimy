package com.mytok.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mytok.app.data.AppViewModel
import com.mytok.app.ui.components.GlassCard
import com.mytok.app.ui.components.NeonButton
import com.mytok.app.ui.theme.AppTheme

@Composable
fun InvoiceScreen(viewModel: AppViewModel, onNavigateBack: () -> Unit) {
    val invoiceItems = viewModel.currentOR?.items ?: emptyList()
    val total = invoiceItems.sumOf { it.price * it.quantity }

    Scaffold(
        containerColor = Color(0xFF05050A),
        topBar = {
            SmallTopAppBar(
                title = { Text("FACTURATION FINALE", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.smallTopAppBarColors(containerColor = Color(0xFF05050A))
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize()) {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text("Détail de l'intervention", color = Color.Cyan, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                    items(invoiceItems) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(it.name, color = Color.White)
                            Text("${it.price * it.quantity} €", color = Color.LightGray)
                        }
                    }
                }
                Divider(color = Color.White.copy(0.1f), modifier = Modifier.padding(vertical = 8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("TOTAL TTC", color = Color.Cyan, fontWeight = FontWeight.ExtraBold)
                    Text("$total €", color = Color.Cyan, fontWeight = FontWeight.ExtraBold)
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            NeonButton(
                text = "GÉNÉRER PDF",
                icon = Icons.Rounded.PictureAsPdf,
                onClick = { /* PDF Generation Logic */ },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}