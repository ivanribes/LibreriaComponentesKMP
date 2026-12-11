package com.ivanribes.libreriacomponentes.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivanribes.libreriacomponentes.tema.LibreriaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmDialog(
    visible: Boolean,
    title: String,
    message: String,
    confirmText: String,
    dismissText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    if (!visible) return
    BasicAlertDialog(onDismissRequest = onDismiss) {
        ContenidoConfirmDialog(
            title = title,
            message = message,
            confirmText = confirmText,
            dismissText = dismissText,
            onConfirm = onConfirm,
            onDismiss = onDismiss,
        )
    }
}

@Composable
fun ContenidoConfirmDialog(
    title: String,
    message: String,
    confirmText: String,
    dismissText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colores = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.widthIn(max = 320.dp),
        shape = MaterialTheme.shapes.extraLarge,
        color = colores.surface,
        contentColor = colores.onSurface,
        border = BorderStroke(1.dp, colores.outline),
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = colores.onSurface,
                modifier = Modifier.semantics { heading() },
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = colores.onSurfaceVariant,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CustomButton(
                    text = dismissText,
                    onClick = onDismiss,
                    style = CustomButtonStyle.Text,
                )
                CustomButton(
                    text = confirmText,
                    onClick = onConfirm,
                )
            }
        }
    }
}

@Composable
private fun MuestraDialogo() {
    Surface(color = MaterialTheme.colorScheme.background) {
        ContenidoConfirmDialog(
            title = "¿Eliminar curso?",
            message = "Se eliminará «Desarrollo de Interfaces» y su progreso. Esta acción no se puede deshacer.",
            confirmText = "Eliminar",
            dismissText = "Cancelar",
            onConfirm = { },
            onDismiss = { },
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(name = "Claro", showBackground = true)
@Composable
private fun ConfirmDialogClaroPreview() {
    LibreriaTheme(darkTheme = false) { MuestraDialogo() }
}

@Preview(name = "Oscuro", showBackground = true)
@Composable
private fun ConfirmDialogOscuroPreview() {
    LibreriaTheme(darkTheme = true) { MuestraDialogo() }
}
