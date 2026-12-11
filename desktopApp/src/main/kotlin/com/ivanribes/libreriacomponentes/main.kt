package com.ivanribes.libreriacomponentes

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Librería de componentes KMP",
        state = rememberWindowState(size = DpSize(1100.dp, 760.dp)),
    ) {
        window.minimumSize = java.awt.Dimension(360, 520)
        App()
    }
}
