package com.example.littlelemonapp

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Onboarding(navController: NavController) {
    // On utilise "remember" pour que Compose se souvienne de ce que l'utilisateur tape
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    val context = LocalContext.current // Permet d'accéder aux SharedPreferences

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome to Little Lemon!", modifier = Modifier.padding(bottom = 32.dp))

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter your name") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Enter your email") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp)
        )

        Button(
            onClick = {
                // Logique pour sauvegarder et naviguer
                if (name.isNotBlank() && email.isNotBlank()) {
                    // SharedPreferences est comme un petit carnet pour noter des infos simples
                    val sharedPreferences = context.getSharedPreferences("LittleLemon", Context.MODE_PRIVATE)
                    with(sharedPreferences.edit()) {
                        putString("USER_NAME", name)
                        putString("USER_EMAIL", email)
                        apply() // Sauvegarde les données
                    }
                    // Navigue vers l'écran principal
                    navController.navigate("home")
                }
            }
        ) {
            Text("Register")
        }
    }
}