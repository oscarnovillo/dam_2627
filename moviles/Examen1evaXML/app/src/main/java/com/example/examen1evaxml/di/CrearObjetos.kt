package com.example.examen1eva.di

import com.example.examen1eva.data.LibroRepository
import com.example.examen1eva.data.PersonaRepository
import com.example.examen1eva.domain.usercases.libros.AddLibroToPersonaUseCase
import com.example.examen1eva.domain.usercases.libros.BorrarLibroUserCase
import com.example.examen1eva.domain.usercases.libros.CargarLibrosUseCase
import com.example.examen1eva.domain.usercases.libros.ChangeLibroLeidoUseCase
import com.example.examen1eva.domain.usercases.personas.BorrarPersonaUseCase
import com.example.examen1eva.domain.usercases.personas.CargarPersonasUseCase


object CrearObjetos{

    private val repositorioLibros = LibroRepository()
    private val repositorioPersonas = PersonaRepository()

    fun cargarLibrosUseCase(): CargarLibrosUseCase {
        return CargarLibrosUseCase(repositorioLibros)
    }

    fun cargarPersonasUseCase(): CargarPersonasUseCase {
        return CargarPersonasUseCase(repositorioPersonas)
    }

    fun borrarPersonaUseCase(): BorrarPersonaUseCase {
        return BorrarPersonaUseCase(repositorioPersonas)
    }

    fun addLibroToPersonaUseCase(): AddLibroToPersonaUseCase {
        return AddLibroToPersonaUseCase(repositorioLibros)
    }

    fun borrarLibroUseCase(): BorrarLibroUserCase {
        return BorrarLibroUserCase(repositorioLibros)
    }

    fun changeLibroLeidoUseCase(): ChangeLibroLeidoUseCase {
        return ChangeLibroLeidoUseCase(repositorioLibros)
    }



}