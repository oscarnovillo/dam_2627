package com.example.examen1eva.domain.modelo

data class Persona(
    val id: Int,
    val nombre: String,
    val libros: List<Libro>,
){
    override fun equals(other: Any?): Boolean =
        this === other || (other is Persona && id == other.id)

    override fun hashCode(): Int = id.hashCode()
}