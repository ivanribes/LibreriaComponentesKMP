package com.ivanribes.libreriacomponentes.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivanribes.libreriacomponentes.tema.LibreriaTheme

@Composable
fun StudentCard(
    name: String,
    subtitle: String,
    badge: String,
    initials: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val colores = MaterialTheme.colorScheme
    val contenido: @Composable () -> Unit = {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AvatarIniciales(iniciales = initials, tamano = 56.dp)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleMedium,
                    color = colores.onSurface,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = colores.onSurfaceVariant,
                )
                EtiquetaChip(texto = badge)
            }
        }
    }
    val forma = MaterialTheme.shapes.medium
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
private fun StudentCardClaroPreview() {
    LibreriaTheme(darkTheme = false) {
        Surface(color = MaterialTheme.colorScheme.background) {
            StudentCard(
                name = "Ivan Ribés Moliner",
                subtitle = "2º DAM - IES Álvaro Falomir",
                badge = "Nota media 8,7",
                initials = "IR",
                modifier = Modifier.padding(16.dp).width(340.dp),
            )
        }
    }
}

@Preview(name = "Oscuro", showBackground = true)
@Composable
private fun StudentCardOscuroPreview() {
    LibreriaTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            StudentCard(
                name = "Ivan Ribés Moliner",
                subtitle = "2º DAM - IES Álvaro Falomir",
                badge = "Nota media 8,7",
                initials = "IR",
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                onClick = { },
            )
        }
    }
}
