package com.example.examen1eva.domain.usercases.personas

import com.example.examen1eva.data.PersonaRepository

class CargarPersonasUseCase(
    private val personaRepository: PersonaRepository

) {

    fun cargarPersonas() = personaRepository.cargarPersonas()



}