package com.ivanribes.libreriacomponentes.demo

import com.ivanribes.libreriacomponentes.modelo.CourseUi
import com.ivanribes.libreriacomponentes.modelo.DashboardStat
import com.ivanribes.libreriacomponentes.modelo.StudentUi

val estadisticasDemo = listOf(
    DashboardStat("12", "Alumnos"),
    DashboardStat("4", "Cursos"),
    DashboardStat("8,7", "Media"),
)

val cursosDemo = listOf(
    CourseUi(
        code = "DI",
        title = "Desarrollo de Interfaces",
        description = "Compose Multiplatform, Material 3 y accesibilidad.",
        progress = 0.6f,
        caption = "60 % completado - 24 h",
    ),
    CourseUi(
        code = "PMM",
        title = "Programación Multimedia y Móviles",
        description = "Aplicaciones Android con Jetpack Compose.",
        progress = 0.45f,
        caption = "45 % completado - 18 h",
    ),
    CourseUi(
        code = "AD",
        title = "Acceso a Datos",
        description = "Persistencia, APIs REST y bases de datos.",
        progress = 0.8f,
        caption = "80 % completado - 32 h",
    ),
)

val alumnosDemo = listOf(
    StudentUi("Ivan Ribés Moliner", "2º DAM - IES Álvaro Falomir", "Nota media 8,7", "IR"),
    StudentUi("Juan Andrés Ferrer", "2º DAM - IES Álvaro Falomir", "Nota media 7,9", "JA"),
    StudentUi("Alex Soler Part", "2º DAM - IES Álvaro Falomir", "Nota media 9,1", "AS"),
)
