package com.example.examen1eva.domain.usercases.personas

import com.example.examen1eva.data.PersonaRepository

class BorrarPersonaUseCase(val repositorioPersonas: PersonaRepository) {

    operator fun invoke(id: Int): Boolean {
        if (repositorioPersonas.tieneLibros(id)) {
            return false
        }
        return repositorioPersonas.borrarPersona(id)
    }
}