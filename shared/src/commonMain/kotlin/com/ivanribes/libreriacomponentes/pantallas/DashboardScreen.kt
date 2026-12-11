package com.ivanribes.libreriacomponentes.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ivanribes.libreriacomponentes.componentes.CourseCard
import com.ivanribes.libreriacomponentes.componentes.CustomButton
import com.ivanribes.libreriacomponentes.componentes.StudentCard
import com.ivanribes.libreriacomponentes.modelo.CourseUi
import com.ivanribes.libreriacomponentes.modelo.DashboardStat
import com.ivanribes.libreriacomponentes.modelo.StudentUi
import com.ivanribes.libreriacomponentes.tema.LibreriaTheme

@Composable
fun DashboardScreen(
    title: String,
    subtitle: String,
    stats: List<DashboardStat>,
    courses: List<CourseUi>,
    students: List<StudentUi>,
    onAddStudent: () -> Unit,
    modifier: Modifier = Modifier,
    coursesTitle: String = "Cursos",
    studentsTitle: String = "Alumnos",
    addStudentText: String = "Añadir alumno",
) {
    val colores = MaterialTheme.colorScheme
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(colores.background),
    ) {
        val columnas = columnasPara(maxWidth)
        val margen = margenPara(maxWidth)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colores.primary)
                    .statusBarsPadding(),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = AnchoMaximoContenido)
                        .fillMaxWidth()
                        .padding(horizontal = margen, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = colores.onPrimary,
                        modifier = Modifier.semantics { heading() },
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = colores.onPrimary,
                    )
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = AnchoMaximoContenido)
                        .fillMaxWidth()
                        .padding(margen),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        stats.forEach { estadistica ->
                            TarjetaEstadistica(
                                estadistica = estadistica,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                    TituloSeccion(coursesTitle)
                    Cuadricula(
                        elementos = courses,
                        columnas = columnas,
                    ) { curso, celda ->
                        CourseCard(
                            code = curso.code,
                            title = curso.title,
                            description = curso.description,
                            progress = curso.progress,
                            caption = curso.caption,
                            modifier = celda,
                        )
                    }
                    TituloSeccion(studentsTitle)
                    Cuadricula(
                        elementos = students,
                        columnas = columnas,
                    ) { alumno, celda ->
                        StudentCard(
                            name = alumno.name,
                            subtitle = alumno.subtitle,
                            badge = alumno.badge,
                            initials = alumno.initials,
                            modifier = celda,
                        )
                    }
                    CustomButton(
                        text = addStudentText,
                        onClick = onAddStudent,
                        modifier = if (columnas == 1) {
                            Modifier.fillMaxWidth()
                        } else {
                            Modifier.widthIn(min = 260.dp)
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun TituloSeccion(texto: String) {
    Text(
        text = texto,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.semantics { heading() },
    )
}

@Composable
private fun TarjetaEstadistica(
    estadistica: DashboardStat,
    modifier: Modifier = Modifier,
) {
    val colores = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .clip(MaterialTheme.shapes.medium)
            .background(colores.secondaryContainer)
            .padding(12.dp)
            .semantics(mergeDescendants = true) { },
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = estadistica.value,
            style = MaterialTheme.typography.titleLarge,
            color = colores.onSecondaryContainer,
        )
        Text(
            text = estadistica.label,
            style = MaterialTheme.typography.labelSmall,
            color = colores.onSecondaryContainer,
        )
    }
}

@Composable
private fun MuestraPanel() {
    DashboardScreen(
        title = "Panel académico",
        subtitle = "2º DAM - Curso 2026/27",
        stats = listOf(
            DashboardStat("12", "Alumnos"),
            DashboardStat("4", "Cursos"),
            DashboardStat("8,7", "Media"),
        ),
        courses = listOf(
            CourseUi(
                code = "DI",
                title = "Desarrollo de Interfaces",
                description = "Compose Multiplatform, Material 3 y accesibilidad.",
                progress = 0.6f,
                caption = "60 % completado - 24 h",
            ),
        ),
        students = listOf(
            StudentUi(
                name = "Ivan Ribés Moliner",
                subtitle = "2º DAM - IES Álvaro Falomir",
                badge = "Nota media 8,7",
                initials = "IR",
            ),
        ),
        onAddStudent = { },
    )
}

@Preview(name = "Claro", showBackground = true)
@Composable
private fun DashboardScreenClaroPreview() {
    LibreriaTheme(darkTheme = false) { MuestraPanel() }
}

@Preview(name = "Oscuro", showBackground = true)
@Composable
private fun DashboardScreenOscuroPreview() {
    LibreriaTheme(darkTheme = true) { MuestraPanel() }
}
