package com.example.recordatorios

data class Recordatorio(
    val id: Int,
    val titulo: String,
    val categoria: Categoria,
    val prioridad: Prioridad,
    val estado: Estado = Estado.Pendiente,
    val descripcion: String? = null,
    val ubicacion: String? = null,
    val fechaAviso: String? = null
) {
    init {
        require(id > 0) {
            "El ID debe ser positivo"
        }
        require(titulo.isNotBlank()) {
            "El titulo no puede estar vacio"
        }
        require(titulo.length <= 100) {
            "El titulo no puede superar los 100 caracteres"
        }
    }
}
