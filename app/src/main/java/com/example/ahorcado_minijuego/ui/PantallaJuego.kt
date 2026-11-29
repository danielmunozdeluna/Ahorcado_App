package com.example.ahorcado_minijuego.ui

import androidx.compose.runtime.Composable
import com.example.ahorcado_minijuego.Logica.mostrarPalabra


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ahorcado_minijuego.Logica.palabraAleatoria
import com.example.ahorcado_minijuego.ui.componentes.CasillaLetra

@Composable
fun PantallaJuego(onVolver: () -> Unit) {
    val palabra by remember { mutableStateOf(palabraAleatoria()) }
    var letrasUsadas by remember { mutableStateOf(emptySet<Char>()) }
    var entrada by remember { mutableStateOf("") }

    val textoPalabra = mostrarPalabra(palabra, letrasUsadas)
    val huecos = textoPalabra.split(" ").map { it.first() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row {
            huecos.forEach { caracter ->
                CasillaLetra(caracter = caracter)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = entrada,
                onValueChange = { entrada = it.take(1).uppercase() },
                singleLine = true,
                label = { Text("Letra") },
                modifier = Modifier.width(90.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = {
                    val letra = entrada.firstOrNull()
                    if (letra != null && letra.isLetter()) {
                        letrasUsadas = letrasUsadas + letra
                    }
                    entrada = ""
                }
            ) {
                Text("Probar letra")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Letras probadas: ${letrasUsadas.joinToString(" ")}")

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onVolver) {
            Text("Volver")
        }
    }
}