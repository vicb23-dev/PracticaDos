package com.example.practicados.views
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
@Composable
fun ListScreen(navController: NavController) {

    val nombres = listOf("Mia", "Danna", "Diego", "Cardiel")

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Nombres:")
        Spacer(modifier = Modifier.height(20.dp))
        nombres.forEach { nombre ->
            Button(
                onClick = { navController.navigate("Details/$nombre")},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(nombre)
            }

            Spacer(modifier = Modifier.height(10.dp))

        }

    }
}