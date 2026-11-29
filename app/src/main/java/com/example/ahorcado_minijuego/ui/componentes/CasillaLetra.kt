package com.example.ahorcado_minijuego.ui.componentes

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CasillaLetra(caracter: Char, modifier: Modifier = Modifier) {
    Text(
        text = caracter.toString(),
        fontSize = 28.sp,
        modifier = modifier.padding(horizontal = 6.dp)
    )
}