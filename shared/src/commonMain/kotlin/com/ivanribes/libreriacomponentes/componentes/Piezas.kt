package com.ivanribes.libreriacomponentes.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun AvatarIniciales(
    iniciales: String,
    tamano: Dp,
    modifier: Modifier = Modifier,
) {
    val colores = MaterialTheme.colorScheme
    Box(
        modifier = modifier
            .size(tamano)
            .clip(CircleShape)
            .background(colores.primaryContainer)
            .clearAndSetSemantics { },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = iniciales,
            style = TextStyle(fontSize = (tamano.value * 0.36f).sp, fontWeight = FontWeight.Bold),
            color = colores.onPrimaryContainer,
        )
    }
}

@Composable
internal fun EtiquetaChip(
    texto: String,
    modifier: Modifier = Modifier,
) {
    val colores = MaterialTheme.colorScheme
    Box(
        modifier = modifier
            .clip(MaterialTheme.shapes.extraSmall)
            .background(colores.secondaryContainer)
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) {
        Text(
            text = texto,
            style = MaterialTheme.typography.labelMedium,
            color = colores.onSecondaryContainer,
        )
    }
}

@Composable
internal fun BarraProgreso(
    progreso: Float,
    modifier: Modifier = Modifier,
) {
    val colores = MaterialTheme.colorScheme
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(colores.surfaceVariant),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progreso)
                .fillMaxHeight()
                .background(colores.primary),
        )
    }
}
