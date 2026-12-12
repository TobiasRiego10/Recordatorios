package com.example.recordatorios

sealed class Categoria(val nombre: String) {
    object Estudio : Categoria("Estudio")
    object Deporte : Categoria("Deporte")
    object Personal : Categoria("Personal")
    object Trabajo : Categoria("Trabajo")
}

sealed class Prioridad(val nombre: String) {
    object Alta : Prioridad("Alta")
    object Media : Prioridad("Media")
    object Baja : Prioridad("Baja")
}

sealed class Estado(val nombre: String) {
    object Pendiente : Estado("Pendiente")
    object Completado : Estado("Completado")
}
