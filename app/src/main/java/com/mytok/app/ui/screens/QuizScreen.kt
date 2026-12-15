package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun QuizScreen(navController: NavController, moduleId: String) {
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showResult by remember { mutableStateOf(false) }

    val questions = listOf(
        Question("Qu'est-ce que l'écosystème MyTok SIA ?", listOf("Une IA décentralisée", "Un réseau social", "Un serveur cloud"), 0),
        Question("Quelle est la spécificité de NEXA 3.3 ?", listOf("IA conversationnelle", "SIA PRO CODE", "Éditeur de texte"), 1)
    )

    Scaffold(
        containerColor = Color(0xFF08080C),
        topBar = {
            SmallTopAppBar(
                title = { Text("Quiz de Validation", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = null, tint = Color(0xFF00FFF5))
                    }
                },
                colors = TopAppBarDefaults.smallTopAppBarColors(containerColor = Color(0xFF08080C))
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            if (showResult) {
                Text("Score Final: $score/${questions.size}", color = Color(0xFFFF00FF), fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(20.dp))
                Button(onClick = { navController.popBackStack() }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9D00FF))) {
                    Text("Retour au catalogue")
                }
            } else {
                val q = questions[currentQuestionIndex]
                Text("Question ${currentQuestionIndex + 1}/${questions.size}", color = Color(0xFF959EB8))
                Spacer(modifier = Modifier.height(16.dp))
                Text(q.text, color = Color.White, fontSize = 20.sp)
                Spacer(modifier = Modifier.height(24.dp))
                q.options.forEachIndexed { index, option ->
                    OutlinedButton(
                        onClick = {
                            if (index == q.correctIndex) score++
                            if (currentQuestionIndex < questions.size - 1) currentQuestionIndex++ else showResult = true
                        },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).border(1.dp, Color(0xFF00FFF5), RoundedCornerShape(8.dp))
                    ) {
                        Text(option, color = Color.White)
                    }
                }
            }
        }
    }
}

data class Question(val text: String, val options: List<String>, val correctIndex: Int)