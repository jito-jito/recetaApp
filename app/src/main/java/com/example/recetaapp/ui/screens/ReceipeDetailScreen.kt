package com.example.recetaapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- COLORES DEL TEMA ---
private val ThemeGreen = Color(0xFF4CAF50)
private val ThemeOrange = Color(0xFFFF9800)
private val ThemeBackground = Color(0xFFFAFAFA)
private val ThemeText = Color(0xFF212121)

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RecipeDetailScreen() {
    // Estado local solo para interacción visual del botón favorito
    var isFavorite by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {}, // Dejamos vacío, el título va en el contenido
                navigationIcon = {
                    IconButton(onClick = { /* Acción vacía visual */ }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = ThemeText
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { isFavorite = !isFavorite }) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorito",
                            tint = if (isFavorite) Color.Red else ThemeText,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = ThemeBackground)
            )
        },
        containerColor = ThemeBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // --- 1. SECCIÓN HERO (IMAGEN Y TÍTULO) ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                // Placeholder de imagen
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(80.dp)
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Cazuela de Vacuno Chilena", // TEXTO FIJO
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = ThemeText
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Chips de info rápida
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    StaticInfoChip(icon = Icons.Filled.Send, text = "45 min", color = ThemeOrange)
                    StaticInfoChip(icon = Icons.Filled.Build, text = "Media", color = ThemeGreen)
                    StaticInfoChip(icon = Icons.Filled.Info, text = "350 kcal", color = Color.Red.copy(alpha = 0.7f))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- 2. TARJETA NUTRICIONAL ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Datos fijos
                    StaticNutrientItem("350", "Kcal", true)
                    StaticNutrientItem("25g", "Prot", false)
                    StaticNutrientItem("40g", "Carb", false)
                    StaticNutrientItem("12g", "Grasas", false)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 3. SECCIÓN INGREDIENTES ---
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)) {
                    Icon(Icons.Filled.Favorite, null, tint = ThemeGreen)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Ingredientes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = ThemeText)
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Lista fija de ingredientes
                        StaticIngredientRow("Asado de tira", "500g")
                        StaticIngredientRow("Papas peladas", "4 un")
                        StaticIngredientRow("Zapallo camote", "250g")
                        StaticIngredientRow("Choclo entero", "2 trozos")
                        StaticIngredientRow("Porotos verdes", "1 taza")
                        StaticIngredientRow("Arroz", "1/2 taza")
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 4. SECCIÓN PREPARACIÓN ---
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)) {
                    Icon(Icons.Filled.Menu, null, tint = ThemeGreen)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Preparación", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = ThemeText)
                }

                // Pasos fijos
                StaticStepRow(1, "En una olla grande, sella la carne con un poco de aceite hasta que esté dorada por todos lados.")
                StaticStepRow(2, "Agrega agua hirviendo, sal, pimentón y orégano. Deja cocinar a fuego medio por 30 minutos.")
                StaticStepRow(3, "Añade las papas y el zapallo. Cocina por 15 minutos adicionales.")
                StaticStepRow(4, "Incorpora el arroz y los choclos. Mantén el hervor suave hasta que el arroz esté cocido.")
                StaticStepRow(5, "Finalmente, agrega los porotos verdes y cocina 5 minutos más. Sirve caliente con cilantro fresco.")
            }

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

// --- COMPONENTES UI AUXILIARES (Solo visuales, sin lógica) ---

@Composable
private fun StaticInfoChip(icon: ImageVector, text: String, color: Color) {
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = text, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = color)
        }
    }
}

@Composable
private fun StaticNutrientItem(value: String, label: String, highlight: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = if (highlight) ThemeOrange else ThemeText
        )
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
    }
}

@Composable
private fun StaticIngredientRow(name: String, amount: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(ThemeGreen))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = name, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge, color = ThemeText)
        Text(text = amount, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, color = ThemeText)
    }
    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
}

@Composable
private fun StaticStepRow(number: Int, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
//        crossAxisAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier.size(36.dp).background(ThemeOrange, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "$number", color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp, lineHeight = 26.sp),
            color = ThemeText
        )
    }
}
