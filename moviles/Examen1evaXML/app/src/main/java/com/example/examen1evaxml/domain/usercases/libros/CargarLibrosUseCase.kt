package com.example.examen1eva.domain.usercases.libros

import com.example.examen1eva.data.LibroRepository
import com.example.examen1eva.domain.modelo.Libro

class CargarLibrosUseCase(private val librosRepository: LibroRepository) {

    fun cargarLibros(personasId : Int): List<Libro> = librosRepository.cargarLibros(personasId)


}