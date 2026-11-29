package com.example.examen1eva.domain.usercases.libros

import com.example.examen1eva.data.LibroRepository
import com.example.examen1eva.domain.modelo.Libro

class ChangeLibroLeidoUseCase  (private val librosRepository: LibroRepository){

    operator fun invoke(libro: Libro,personaid:Int): Libro {
        val libroActualizado = libro.copy(leido = !libro.leido)
        librosRepository.updateLibro(libroActualizado,personaid)
        return libroActualizado
    }
}