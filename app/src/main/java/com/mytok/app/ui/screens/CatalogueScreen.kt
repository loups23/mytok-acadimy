package com.mytok.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mytok.app.ui.theme.AppTheme
import kotlinx.coroutines.delay

data class Course(val id: String, val title: String, val level: String, val imageUrl: String)

@Composable
fun CatalogueScreen(onCourseClick: (String) -> Unit) {
    var isLoading by remember { mutableStateOf(true) }
    val courses = listOf(
        Course("1", "NEXA 2.2 ELITE", "Expert", "https://images.unsplash.com/photo-1677442136019-21780ecad995"),
        Course("2", "IA Débutant", "Débutant", "https://images.unsplash.com/photo-1677442135703-17da315658d1"),
        Course("3", "SIA Pro Code", "Expert", "https://images.unsplash.com/photo-1677442136019-21780ecad995")
    )

    LaunchedEffect(Unit) {
        delay(1500)
        isLoading = false
    }

    Scaffold(containerColor = Color(0xFF08080c)) {
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF00fff5))
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                modifier = Modifier.padding(it)
            ) {
                items(courses) { course ->
                    Card(
                        modifier = Modifier.padding(8.dp).fillMaxWidth().sizeIn(minHeight = 180.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF16162a)),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            AsyncImage(
                                model = course.imageUrl,
                                contentDescription = null,
                                modifier = Modifier.fillMaxWidth().height(80.dp).clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = course.title, color = Color.White, fontWeight = FontWeight.Bold)
                            Text(text = course.level, color = Color(0xFFb3b8d0), fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}