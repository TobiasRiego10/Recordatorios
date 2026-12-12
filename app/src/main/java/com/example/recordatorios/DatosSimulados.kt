package com.example.recordatorios

import androidx.compose.ui.graphics.Color

object DatosSimulados {

    val recordatorios: List<Recordatorio> = listOf(
        Recordatorio(
            1, "Entregar actividad API 1",
            Categoria.Estudio, Prioridad.Alta
        ),
        Recordatorio(
            2, "Entrenamiento de futbol",
            Categoria.Deporte, Prioridad.Media
        ),
        Recordatorio(
            3, "Comprar alimentos",
            Categoria.Personal, Prioridad.Baja,
            Estado.Completado
        ),
        Recordatorio(
            4, "Estudiar programacion",
            Categoria.Estudio, Prioridad.Alta
        ),
        Recordatorio(
            5, "Organizar tareas semanales",
            Categoria.Trabajo, Prioridad.Media,
            Estado.Completado
        )
    )

    val categorias: Set<Categoria> =
        recordatorios.map { it.categoria }.toSet()

    val colores: Map<Categoria, Color> = mapOf(
        Categoria.Estudio to Color(0xFF1565C0),
        Categoria.Deporte to Color(0xFF2E7D32),
        Categoria.Personal to Color(0xFF7B1FA2),
        Categoria.Trabajo to Color(0xFFEF6C00)
    )

    fun filtrarPorEstado(estado: Estado): List<Recordatorio> {
        return recordatorios.filter { it.estado == estado }
    }

    fun filtrarPorPrioridad(prioridad: Prioridad): List<Recordatorio> {
        return recordatorios.filter { it.prioridad == prioridad }
    }
}