package com.example.examen1eva.data

import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona

class LibroRepository {

    fun cargarLibros(personaId: Int) : List<Libro> = BaseDeDatos.personas
        .find { it.id == personaId }?.libros
        .orEmpty().toList()

    fun addLibroToPersona(libro: Libro, persona: Persona) {
        BaseDeDatos.nextIdLibro++

        BaseDeDatos.personas.replaceAll {
            if (it.id == persona.id) it.copy(libros = it.libros + libro.copy(id = BaseDeDatos.nextIdLibro)) else it
        }

    }

    fun borrarLibro(libroId: Int, personaId: Int) {
        BaseDeDatos.personas.replaceAll { persona ->
            if (persona.id == personaId) persona.copy(libros = (persona.libros - persona.libros.find { it.id == libroId }) as List<Libro>) else persona
        }
    }

    fun updateLibro(libroActualizado: Libro, personaid: Int) {
        BaseDeDatos.personas.replaceAll { persona ->
            if (persona.id == personaid) persona.copy(libros = persona.libros.map { if (it.id == libroActualizado.id) libroActualizado else it }) else persona
        }
    }
}