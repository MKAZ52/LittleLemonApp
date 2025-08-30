package com.example.littlelemonapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Une "data class" est parfaite pour représenter un objet simple comme un plat
data class MenuItem(val title: String, val description: String, val price: String)

@Composable
fun Home(navController: NavController) {
    // Notre fausse liste de plats. Dans un vrai projet, cela viendrait d'internet.
    val menuItems = listOf(
        MenuItem("Greek Salad", "The famous greek salad of crispy lettuce...", "$12.99"),
        MenuItem("Bruschetta", "Our Bruschetta is made from grilled bread...", "$5.99"),
        MenuItem("Lemon Dessert", "This comes straight from grandma’s recipe book...", "$8.50")
    )

    var searchPhrase by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Section Héros
        Text("Little Lemon", fontSize = 32.sp)
        Text("We are a family-owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.")
        TextField(
            value = searchPhrase,
            onValueChange = { searchPhrase = it },
            label = { Text("Search menu") },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 16.dp)
        )
        Button(onClick = { navController.navigate("profile") }) {
            Text("Go to Profile")
        }

        // Liste du Menu
        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            // On filtre la liste en fonction de la recherche
            val filteredItems = if (searchPhrase.isBlank()) {
                menuItems
            } else {
                menuItems.filter { it.title.contains(searchPhrase, ignoreCase = true) }
            }

            items(filteredItems) { menuItem ->
                MenuItemCard(menuItem)
            }
        }
    }
}

@Composable
fun MenuItemCard(menuItem: MenuItem) {
    Row(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
        Column {
            Text(menuItem.title, fontSize = 20.sp)
            Text(menuItem.description)
            Text(menuItem.price, modifier = Modifier.padding(top = 8.dp))
        }
    }
}