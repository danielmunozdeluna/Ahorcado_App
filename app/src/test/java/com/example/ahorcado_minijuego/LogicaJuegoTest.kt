package com.example.ahorcado_minijuego

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class LogicaJuegoTest {
    @Test
    fun sinLetrasAcertadas() {
        assertEquals("_ _ _ _ _ _", mostrarPalabra("KOTLIN", setOf('A', 'E')))
    }

    @Test
    fun conLetrasAcertadas() {
        assertEquals("_ O _ _ I N", mostrarPalabra("KOTLIN", setOf('O', 'I', 'N')))
    }
}