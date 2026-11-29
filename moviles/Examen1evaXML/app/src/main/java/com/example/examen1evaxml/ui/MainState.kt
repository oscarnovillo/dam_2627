package com.example.examen1eva.ui

import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona

data class MainState(
    var personas: List<Persona>    = emptyList(),
    var personaSeleccionada : Persona? = null,
    var libroSeleccionadoId : Int? = null,
    var libros: List<Libro> = emptyList(),
    var limpiarFormulario : Boolean = false,
    var libroNuevo : Libro,

    var mensaje : String? = null,



    )
