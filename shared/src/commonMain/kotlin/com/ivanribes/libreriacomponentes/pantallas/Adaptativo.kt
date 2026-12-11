package com.ivanribes.libreriacomponentes.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

internal val AnchoMaximoContenido = 1200.dp

internal fun columnasPara(ancho: Dp, maximo: Int = 3): Int = when {
    ancho < 600.dp -> 1
    ancho < 960.dp -> minOf(2, maximo)
    else -> minOf(3, maximo)
}

internal fun margenPara(ancho: Dp): Dp = if (ancho < 600.dp) 16.dp else 24.dp

@Composable
internal fun <T> Cuadricula(
    elementos: List<T>,
    columnas: Int,
    modifier: Modifier = Modifier,
    separacion: Dp = 12.dp,
    contenido: @Composable (T, Modifier) -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(separacion),
    ) {
        elementos.chunked(columnas).forEach { fila ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Max),
                horizontalArrangement = Arrangement.spacedBy(separacion),
            ) {
                fila.forEach { elemento ->
                    contenido(elemento, Modifier.weight(1f).fillMaxHeight())
                }
                repeat(columnas - fila.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
