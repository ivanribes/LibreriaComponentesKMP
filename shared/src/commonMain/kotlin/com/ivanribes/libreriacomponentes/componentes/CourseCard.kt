package com.ivanribes.libreriacomponentes.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivanribes.libreriacomponentes.tema.LibreriaTheme

@Composable
fun CourseCard(
    code: String,
    title: String,
    description: String,
    progress: Float,
    caption: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val colores = MaterialTheme.colorScheme
    val avance = progress.coerceIn(0f, 1f)
    val contenido: @Composable () -> Unit = {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colores.primary)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
                    .clearAndSetSemantics { },
            ) {
                Text(
                    text = code,
                    style = TextStyle(fontSize = 32.sp, lineHeight = 40.sp, fontWeight = FontWeight.Bold),
                    color = colores.onPrimary,
                )
            }
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = colores.onSurface,
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                    color = colores.onSurfaceVariant,
                )
                BarraProgreso(
                    progreso = avance,
                    modifier = Modifier.semantics {
                        progressBarRangeInfo = ProgressBarRangeInfo(avance, 0f..1f)
                    },
                )
                Text(
                    text = caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = colores.onSurfaceVariant,
                )
            }
        }
    }
    val forma = MaterialTheme.shapes.large
    val borde = BorderStroke(1.dp, colores.surfaceVariant)
    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier.semantics { role = Role.Button },
            shape = forma,
            color = colores.surface,
            contentColor = colores.onSurface,
            border = borde,
            content = contenido,
        )
    } else {
        Surface(
            modifier = modifier.semantics(mergeDescendants = true) { },
            shape = forma,
            color = colores.surface,
            contentColor = colores.onSurface,
            border = borde,
            content = contenido,
        )
    }
}

@Preview(name = "Claro", showBackground = true)
@Composable
private fun CourseCardClaroPreview() {
    LibreriaTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CourseCard(
                code = "DI",
                title = "Desarrollo de Interfaces",
                description = "Compose Multiplatform, Material 3 y accesibilidad.",
                progress = 0.6f,
                caption = "60 % completado - 24 h",
                modifier = Modifier.padding(16.dp).width(340.dp),
            )
        }
    }
}

@Preview(name = "Oscuro", showBackground = true)
@Composable
private fun CourseCardOscuroPreview() {
    LibreriaTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CourseCard(
                code = "DI",
                title = "Desarrollo de Interfaces",
                description = "Compose Multiplatform, Material 3 y accesibilidad.",
                progress = 0.6f,
                caption = "60 % completado - 24 h",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                onClick = { },
            )
        }
    }
}
