package com.ivanribes.libreriacomponentes

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivanribes.libreriacomponentes.componentes.ConfirmDialog
import com.ivanribes.libreriacomponentes.componentes.CourseCard
import com.ivanribes.libreriacomponentes.componentes.CustomButton
import com.ivanribes.libreriacomponentes.componentes.CustomButtonStyle
import com.ivanribes.libreriacomponentes.componentes.StudentCard
import com.ivanribes.libreriacomponentes.demo.alumnosDemo
import com.ivanribes.libreriacomponentes.demo.cursosDemo
import com.ivanribes.libreriacomponentes.demo.estadisticasDemo
import com.ivanribes.libreriacomponentes.modelo.StudentUi
import com.ivanribes.libreriacomponentes.pantallas.AnchoMaximoContenido
import com.ivanribes.libreriacomponentes.pantallas.DashboardScreen
import com.ivanribes.libreriacomponentes.pantallas.margenPara
import com.ivanribes.libreriacomponentes.tema.LibreriaTheme

private enum class DialogoApp { Ninguno, AnadirAlumno, EliminarCurso }

@Composable
fun App(oscuroInicial: Boolean? = null) {
    var oscuroElegido by rememberSaveable { mutableStateOf<Boolean?>(oscuroInicial) }
    var pestana by rememberSaveable { mutableStateOf(0) }
    var dialogo by rememberSaveable { mutableStateOf(DialogoApp.Ninguno.ordinal) }
    val alumnos = remember { mutableStateListOf<StudentUi>().apply { addAll(alumnosDemo) } }
    var nuevos by rememberSaveable { mutableStateOf(0) }
    val estadisticas = estadisticasDemo.mapIndexed { indice, estadistica ->
        if (indice == 0) estadistica.copy(value = (estadistica.value.toInt() + nuevos).toString()) else estadistica
    }
    val oscuro = oscuroElegido ?: isSystemInDarkTheme()

    LibreriaTheme(darkTheme = oscuro) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        ) {
            Row(
                modifier = Modifier
                    .statusBarsPadding()
                    .align(Alignment.CenterHorizontally)
                    .widthIn(max = AnchoMaximoContenido)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CustomButton(
                    text = "Panel",
                    onClick = { pestana = 0 },
                    style = if (pestana == 0) CustomButtonStyle.Filled else CustomButtonStyle.Outlined,
                )
                CustomButton(
                    text = "Galería",
                    onClick = { pestana = 1 },
                    style = if (pestana == 1) CustomButtonStyle.Filled else CustomButtonStyle.Outlined,
                )
                Spacer(modifier = Modifier.weight(1f))
                CustomButton(
                    text = if (oscuro) "Claro" else "Oscuro",
                    onClick = { oscuroElegido = !oscuro },
                    style = CustomButtonStyle.Tonal,
                )
            }
            Box(modifier = Modifier.weight(1f)) {
                if (pestana == 0) {
                    DashboardScreen(
                        title = "Panel académico",
                        subtitle = "2º DAM - Curso 2026/27",
                        stats = estadisticas,
                        courses = cursosDemo,
                        students = alumnos,
                        onAddStudent = { dialogo = DialogoApp.AnadirAlumno.ordinal },
                    )
                } else {
                    Galeria(onMostrarDialogo = { dialogo = DialogoApp.EliminarCurso.ordinal })
                }
            }
        }
        when (DialogoApp.entries[dialogo]) {
            DialogoApp.Ninguno -> Unit
            DialogoApp.AnadirAlumno -> ConfirmDialog(
                visible = true,
                title = "¿Añadir alumno?",
                message = "Se añadirá un alumno nuevo a 2º DAM. Podrás editar sus datos después.",
                confirmText = "Añadir",
                dismissText = "Cancelar",
                onConfirm = {
                    nuevos += 1
                    alumnos.add(
                        StudentUi(
                            name = "Alumno nuevo $nuevos",
                            subtitle = "2º DAM - IES Álvaro Falomir",
                            badge = "Sin nota",
                            initials = "A$nuevos",
                        ),
                    )
                    dialogo = DialogoApp.Ninguno.ordinal
                },
                onDismiss = { dialogo = DialogoApp.Ninguno.ordinal },
            )
            DialogoApp.EliminarCurso -> ConfirmDialog(
                visible = true,
                title = "¿Eliminar curso?",
                message = "Se eliminará «Desarrollo de Interfaces» y su progreso. Esta acción no se puede deshacer.",
                confirmText = "Eliminar",
                dismissText = "Cancelar",
                onConfirm = { dialogo = DialogoApp.Ninguno.ordinal },
                onDismiss = { dialogo = DialogoApp.Ninguno.ordinal },
            )
        }
    }
}

@Composable
private fun Galeria(onMostrarDialogo: () -> Unit) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val ancho = maxWidth >= 840.dp
        val margen = margenPara(maxWidth)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter,
        ) {
            if (ancho) {
                Row(
                    modifier = Modifier
                        .widthIn(max = AnchoMaximoContenido)
                        .fillMaxWidth()
                        .padding(margen),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        SeccionTarjetas()
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        SeccionBotones(onMostrarDialogo)
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxWidth()
                        .padding(margen),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    SeccionTarjetas()
                    SeccionBotones(onMostrarDialogo)
                }
            }
        }
    }
}

@Composable
private fun SeccionTarjetas() {
    Titulo("StudentCard")
    val alumno = alumnosDemo.first()
    StudentCard(
        name = alumno.name,
        subtitle = alumno.subtitle,
        badge = alumno.badge,
        initials = alumno.initials,
        modifier = Modifier.fillMaxWidth(),
        onClick = { },
    )
    Titulo("CourseCard")
    val curso = cursosDemo.first()
    CourseCard(
        code = curso.code,
        title = curso.title,
        description = curso.description,
        progress = curso.progress,
        caption = curso.caption,
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun SeccionBotones(onMostrarDialogo: () -> Unit) {
    Titulo("CustomButton")
    CustomButton(text = "Guardar", onClick = { }, leadingIcon = Icons.Filled.Add)
    CustomButton(text = "Ver detalle", onClick = { }, style = CustomButtonStyle.Tonal)
    CustomButton(text = "Cancelar", onClick = { }, style = CustomButtonStyle.Outlined)
    CustomButton(text = "Omitir", onClick = { }, style = CustomButtonStyle.Text)
    CustomButton(text = "No disponible", onClick = { }, enabled = false)
    Titulo("ConfirmDialog")
    CustomButton(
        text = "Mostrar diálogo",
        onClick = onMostrarDialogo,
        style = CustomButtonStyle.Tonal,
    )
}

@Composable
private fun Titulo(texto: String) {
    Text(
        text = texto,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.semantics { heading() },
    )
}

@Preview(name = "Claro", showBackground = true, widthDp = 420, heightDp = 860)
@Composable
private fun AppClaroPreview() {
    App(oscuroInicial = false)
}

@Preview(name = "Oscuro", showBackground = true, widthDp = 420, heightDp = 860)
@Composable
private fun AppOscuroPreview() {
    App(oscuroInicial = true)
}

@Preview(name = "Ancho claro", showBackground = true, widthDp = 1100, heightDp = 760)
@Composable
private fun AppAnchoClaroPreview() {
    App(oscuroInicial = false)
}

@Preview(name = "Ancho oscuro", showBackground = true, widthDp = 1100, heightDp = 760)
@Composable
private fun AppAnchoOscuroPreview() {
    App(oscuroInicial = true)
}
