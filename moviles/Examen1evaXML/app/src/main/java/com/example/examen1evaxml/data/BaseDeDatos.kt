package com.example.examen1eva.data

import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona

object BaseDeDatos {

    var nextIdLibro = 8

    var personas =mutableListOf(
        Persona(
            id = 1,
            nombre = "Juan",
            libros = listOf(
                Libro(
                    id = 1,
                    titulo = "Libro 1",
                    autor = "Autor 1",
                    leido = true,
                    genero = "Ficción"
                ),
                Libro(
                    id = 2,
                    titulo = "Libro 2",
                    autor = "Autor 2",
                    leido = true,
                    genero = "Ficción"
                ),
                Libro(
                    id = 3,
                    titulo = "Libro 3",
                    autor = "Autor 3",
                    leido = true,
                    genero = "Ficción"
                ),
                Libro(
                    id = 4,
                    titulo = "Libro 4",
                    autor = "Autor 4",
                    leido = true,
                    genero = "Ficción"
                ),
                Libro(
                    id = 5,
                    titulo = "Libro 5",
                    autor = "Autor 5",
                    leido = true,
                    genero = "Ficción"
                ),

                )
        ),
        Persona(
            id = 2,
            nombre = "Pedro",
            libros = listOf(
                Libro(
                    id = 6,
                    titulo = "Libro 1",
                    autor = "Autor 1",
                    leido = true,
                    genero = "Ficción"
                )
            )
        ),
        Persona(
            id = 3,
            nombre = "Maria",
            libros = listOf(
                Libro(
                    id = 7,
                    titulo = "Libro 1",
                    autor = "Autor 1",
                    leido = true,
                    genero = "Ficción"
                )
            )
        ),
        Persona(
            id = 4,
            nombre = "Morron",
            libros = emptyList(),
        ),
    )

}