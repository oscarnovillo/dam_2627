package com.example.examen1eva.domain.usercases.libros

import com.example.examen1eva.data.LibroRepository
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona

class AddLibroToPersonaUseCase(private val librosRepository: LibroRepository) {

    operator fun invoke (libro: Libro, persona: Persona) {
        // Lógica para agregar el libro a la persona
        librosRepository.addLibroToPersona(libro, persona)
    }
}