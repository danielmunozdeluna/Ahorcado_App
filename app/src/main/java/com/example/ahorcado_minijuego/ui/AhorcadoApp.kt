package com.example.ahorcado_minijuego.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AhorcadoApp (){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "inicio") {
        composable("inicio") {
            PantallaInicio(onNuevaPartida = { navController.navigate("juego") })
        }
        composable("juego") {
            PantallaJuego(onVolver = { navController.popBackStack() })
        }
    }

}