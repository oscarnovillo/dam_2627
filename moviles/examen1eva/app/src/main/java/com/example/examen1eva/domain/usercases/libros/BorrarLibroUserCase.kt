package com.example.examen1eva.domain.usercases.libros

import com.example.examen1eva.data.LibroRepository

class BorrarLibroUserCase (private val librosRepository: LibroRepository){

    operator fun invoke(libroId: Int, personaId: Int) {
        librosRepository.borrarLibro(libroId, personaId)
    }
}