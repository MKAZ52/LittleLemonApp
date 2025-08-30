package com.example.littlelemonapp

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.core.content.edit // Cet import est important

@Composable
fun Profile(navController: NavController) {
    val context = LocalContext.current
    val sharedPreferences = context.getSharedPreferences("LittleLemon", Context.MODE_PRIVATE)

    val name = sharedPreferences.getString("USER_NAME", "N/A") ?: "N/A"
    val email = sharedPreferences.getString("USER_EMAIL", "N/A") ?: "N/A"

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Profile", fontSize = 32.sp, modifier = Modifier.padding(bottom = 32.dp))
        Text("Name: $name", fontSize = 18.sp)
        Text("Email: $email", fontSize = 18.sp, modifier = Modifier.padding(bottom = 32.dp))

        Button(
            onClick = {
                // On efface les données
                sharedPreferences.edit { // <-- LIGNE CORRIGÉE
                    clear()
                }
                // On retourne à l'écran d'accueil et on nettoie l'historique de navigation
                navController.navigate("onboarding") {
                    popUpTo(0) // Efface toutes les pages précédentes
                }
            }
        ) {
            Text("Log out")
        }
    }
}