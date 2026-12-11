package com.ivanribes.libreriacomponentes.modelo

data class DashboardStat(val value: String, val label: String)

data class CourseUi(
    val code: String,
    val title: String,
    val description: String,
    val progress: Float,
    val caption: String,
)

data class StudentUi(
    val name: String,
    val subtitle: String,
    val badge: String,
    val initials: String,
)
