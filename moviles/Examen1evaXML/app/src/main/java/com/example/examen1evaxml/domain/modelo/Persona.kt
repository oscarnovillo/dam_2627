package com.example.examen1eva.domain.modelo

data class Persona(
    val id: Int,
    val nombre: String,
    val libros: List<Libro>,
)