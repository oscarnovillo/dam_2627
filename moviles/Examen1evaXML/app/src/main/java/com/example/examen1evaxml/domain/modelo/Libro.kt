package com.example.examen1eva.domain.modelo

data class Libro(
    val id: Int = 0,
    val titulo: String = "",
    val autor: String = "",
    val leido: Boolean = false,
    val genero: String = ""
)
