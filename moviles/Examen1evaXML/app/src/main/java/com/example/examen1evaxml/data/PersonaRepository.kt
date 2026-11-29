package com.example.examen1eva.data

import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona

class PersonaRepository {

    fun borrarPersona(id: Int): Boolean {
        return BaseDeDatos.personas.removeIf { it.id == id }
    }

    fun tieneLibros(id: Int): Boolean {
        return BaseDeDatos.personas.find { it.id == id }?.libros?.isNotEmpty() ?: false
    }

    fun cargarPersonas(): List<Persona> =  BaseDeDatos.personas.toList()



}