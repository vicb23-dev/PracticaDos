package com.example.practicados.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.practicados.views.ConfirmationScreen
import com.example.practicados.views.ListScreen
import com.example.practicados.views.DetailsScreen


@Composable

fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "List"
    ) {

        composable("List"){
        ListScreen(navController)
    }
    composable("Details/{nombre}",
    arguments = listOf(
        navArgument("nombre"){
            type = NavType.StringType
        }
    ))
    {
        val nombre = it.arguments?.getString("nombre")?:""
        DetailsScreen(navController,nombre)
    }
    composable("Confirmation"){
        ConfirmationScreen(navController)
    }

}
}

