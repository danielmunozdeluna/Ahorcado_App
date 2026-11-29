package com.example.ahorcado_minijuego.Logica

val palabras = listOf("JUEGO", "LIBRO", "ORDENADOR", "NOMBRE", "CODIGO", "PANTALLA")

fun palabraAleatoria(): String = palabras.random()

fun mostrarPalabra(palabra: String, letrasUsadas: Set<Char>): String {
    return palabra.map { letra ->
        if (letra in letrasUsadas) letra else '_'
    }.joinToString(" ")
}