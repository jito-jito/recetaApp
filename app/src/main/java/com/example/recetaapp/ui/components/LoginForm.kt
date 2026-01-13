package com.example.recetaapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recetaapp.ui.theme.BandGreen
import com.example.recetaapp.ui.theme.BordernSoft
import com.example.recetaapp.ui.theme.TextMuted

//@Preview(showBackground = true)
@Composable
fun LoginForm() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)

    ){
        Column(modifier = Modifier.padding(18.dp)) { }

        Text(
            text = "Entrar vía Redes Sociales",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = TextMuted,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            SocialCircle(
                label = "F",
                accent = BandGreen,
            )
            Spacer(modifier = Modifier.width(12.dp))

            SocialCircle(
                label = "X",
                accent = BandGreen,
            )
            Spacer(modifier = Modifier.width(12.dp))

            SocialCircle(
                label = "I",
                accent = BandGreen,
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        Divider(color = BordernSoft, thickness = 1.dp)
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "o inicia con Email",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = TextMuted,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 12.dp, start = 12.dp),

            label = { Text(text = "Correo Electronico") },

            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null, tint = BandGreen)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BandGreen,
                unfocusedContainerColor = BordernSoft,
                focusedLabelColor = BandGreen,
                cursorColor = BandGreen,
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 12.dp, start = 12.dp),

            label = { Text(text = "Password") },

            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null, tint = BandGreen)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BandGreen,
                unfocusedContainerColor = BordernSoft,
                focusedLabelColor = BandGreen,
                cursorColor = BandGreen,
            )
        )


        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 12.dp, start = 12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BandGreen,
                contentColor = Color.White
            )
        ) {
            Text(text = "Iniciar Sesión")
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}