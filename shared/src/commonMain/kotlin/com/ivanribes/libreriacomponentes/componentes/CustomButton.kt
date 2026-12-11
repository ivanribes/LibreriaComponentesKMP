package com.ivanribes.libreriacomponentes.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivanribes.libreriacomponentes.tema.LibreriaTheme

enum class CustomButtonStyle { Filled, Tonal, Outlined, Text }

@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: CustomButtonStyle = CustomButtonStyle.Filled,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null,
) {
    val colores = MaterialTheme.colorScheme
    val forma = RoundedCornerShape(24.dp)
    val relleno = PaddingValues(horizontal = 24.dp)
    val tamano = modifier.heightIn(min = 48.dp)
    val contenidoDeshabilitado = colores.onSurface.copy(alpha = 0.38f)
    val contenido: @Composable RowScope.() -> Unit = {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
    when (style) {
        CustomButtonStyle.Filled -> Button(
            onClick = onClick,
            modifier = tamano,
            enabled = enabled,
            shape = forma,
            colors = ButtonDefaults.buttonColors(
                containerColor = colores.primary,
                contentColor = colores.onPrimary,
                disabledContainerColor = colores.surfaceVariant,
                disabledContentColor = contenidoDeshabilitado,
            ),
            contentPadding = relleno,
            content = contenido,
        )

        CustomButtonStyle.Tonal -> FilledTonalButton(
            onClick = onClick,
            modifier = tamano,
            enabled = enabled,
            shape = forma,
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = colores.primaryContainer,
                contentColor = colores.onPrimaryContainer,
                disabledContainerColor = colores.surfaceVariant,
                disabledContentColor = contenidoDeshabilitado,
            ),
            contentPadding = relleno,
            content = contenido,
        )

        CustomButtonStyle.Outlined -> OutlinedButton(
            onClick = onClick,
            modifier = tamano,
            enabled = enabled,
            shape = forma,
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = colores.primary,
                disabledContentColor = contenidoDeshabilitado,
            ),
            border = BorderStroke(
                width = 1.dp,
                color = if (enabled) colores.outline else colores.onSurface.copy(alpha = 0.12f),
            ),
            contentPadding = relleno,
            content = contenido,
        )

        CustomButtonStyle.Text -> TextButton(
            onClick = onClick,
            modifier = tamano,
            enabled = enabled,
            shape = forma,
            colors = ButtonDefaults.textButtonColors(
                contentColor = colores.primary,
                disabledContentColor = contenidoDeshabilitado,
            ),
            contentPadding = relleno,
            content = contenido,
        )
    }
}

@Composable
private fun MuestraBotones() {
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            CustomButton(text = "Guardar", onClick = { })
            CustomButton(text = "Ver detalle", onClick = { }, style = CustomButtonStyle.Tonal)
            CustomButton(text = "Cancelar", onClick = { }, style = CustomButtonStyle.Outlined)
            CustomButton(text = "Omitir", onClick = { }, style = CustomButtonStyle.Text)
            CustomButton(text = "No disponible", onClick = { }, enabled = false)
        }
    }
}

@Preview(name = "Claro", showBackground = true)
@Composable
private fun CustomButtonClaroPreview() {
    LibreriaTheme(darkTheme = false) { MuestraBotones() }
}

@Preview(name = "Oscuro", showBackground = true)
@Composable
private fun CustomButtonOscuroPreview() {
    LibreriaTheme(darkTheme = true) { MuestraBotones() }
}
