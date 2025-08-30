package com.example.littlelemonapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedPreferences = getSharedPreferences("LittleLemon", MODE_PRIVATE)
        val isLoggedIn = sharedPreferences.contains("USER_NAME")

        setContent {
            AppNavigation(isLoggedIn)
        }
    }
}

@Composable
fun AppNavigation(isLoggedIn: Boolean) {
    val navController = rememberNavController()
    // On décide de la page de démarrage en fonction de si l'utilisateur est déjà connecté
    val startDestination = if (isLoggedIn) "home" else "onboarding"

    NavHost(navController = navController, startDestination = startDestination) {
        composable("onboarding") {
            Onboarding(navController)
        }
        composable("home") {
            Home(navController)
        }
        composable("profile") {
            Profile(navController)
        }
    }
}