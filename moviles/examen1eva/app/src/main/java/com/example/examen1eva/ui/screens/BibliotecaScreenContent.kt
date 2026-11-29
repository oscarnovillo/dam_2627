package com.example.examen1eva.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona
import com.example.examen1eva.ui.MainState
import com.example.examen1eva.ui.common.FormularioLibro
import com.example.examen1eva.ui.common.ListaLibros
import com.example.examen1eva.ui.common.ListaPersonas
import com.example.examen1eva.ui.theme.BibliotecaTheme


@Composable
fun BibliotecaScreenContent(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onSeleccionarPersona: (Persona) -> Unit,
    onBorrarPersona: (Int) -> Unit,
    onChangeLibro: (Libro) -> Unit,
    onChangeLibroLeido: (Libro) -> Unit,
    onAddLibro: (Libro) -> Unit,
    onBorrarLibro: (Libro) -> Unit,
) {

    Scaffold(modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
        ) {

            // CABECERA

            Cabecera(
                modifier = Modifier
                    .weight(0.1f)
                    .padding(10.dp)
            )

            ListaPersonas(
                personas = state.personas,
                personaSeleccionada = state.personaSeleccionada,
                onChangePersonaSeleccionada = { persona ->
                    onSeleccionarPersona(persona)
                },
                onBorrarPersona = { id ->
                    onBorrarPersona(id)
                },
                modifier = Modifier
                    .weight(0.2f)
                    .padding(10.dp)
            )

            Spacer(Modifier.height(10.dp))

            ListaLibros(
                libros = state.libros,
                nombrePersona = state.personaSeleccionada?.nombre ?: "",
                modifier = Modifier
                    .weight(0.5f)
                    .padding(10.dp),
                onCambiarLeido = { libro ->
                    onChangeLibroLeido(libro)
                },
                onBorrarLibro = { libro ->
                    onBorrarLibro(libro)
                }
            )

            FormularioLibro(
                libro = state.libroNuevo,
                enableAñadir = state.personaSeleccionada != null,
                onChangeLibro = { nuevoLibro ->
                    onChangeLibro(nuevoLibro)
                },
                onAddLibro = { nuevoLibro ->

                    onAddLibro(nuevoLibro)
                },
                modifier = Modifier
                    .weight(0.25f)
                    .padding(10.dp)
            )
        }
    }
}


@Composable
fun Cabecera(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primary,
            )
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.AutoMirrored.Filled.MenuBook,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(36.dp)
        )

        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.fillMaxHeight()) {
            Text(
                "Mi biblioteca",
                color = Color.White,
                fontSize = 20.sp,
                lineHeight = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Personas y Collección de libros",
                color = MaterialTheme.colorScheme.onSecondary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

        }
    }
    
}

@Preview(

    showBackground = true,
    showSystemUi = true,
    device = "id:pixel_7_pro",
)
@Composable
fun BibliotecaScreenPreview() {
    BibliotecaTheme {
        BibliotecaScreenContent(
            state = MainState(
                personas = listOf(
                    Persona(
                        id = 1,
                        nombre = "Puan",
                        libros = listOf(
                            Libro(
                                titulo = "Libro 1",
                                autor = "Autor 1",
                                leido = true,
                                genero = "Ficción"
                            ),
                            Libro(
                                titulo = "Libro 1",
                                autor = "Autor 1",
                                leido = true,
                                genero = "Ficción"
                            ),
                            Libro(
                                titulo = "Libro 1",
                                autor = "Autor 1",
                                leido = true,
                                genero = "Ficción"
                            ),
                            Libro(
                                titulo = "Libro 1",
                                autor = "Autor 1",
                                leido = true,
                                genero = "Ficción"
                            ),
                            Libro(
                                titulo = "Libro 1",
                                autor = "Autor 1",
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
                                titulo = "Libro 1",
                                autor = "Autor 1",
                                leido = true,
                                genero = "Ficción"
                            )
                        )
                    ),
                ),
                personaSeleccionada = Persona(
                    id = 2,
                    nombre = "Pedro",
                    libros = listOf(
                        Libro(
                            titulo = "Libro 1",
                            autor = "Autor 1",
                            leido = true,
                            genero = "Ficción"
                        )
                    )
                ),
                libros = listOf(
                    Libro(
                        titulo = "Libro 1",
                        autor = "Autor 1",
                        leido = true,
                        genero = "Ficción"
                    )
                ),

                libroNuevo = Libro()
            ),
            snackbarHostState = SnackbarHostState(),
            onSeleccionarPersona = {},
            onBorrarPersona = {},
            onChangeLibro = {},
            onBorrarLibro = {},
            onChangeLibroLeido = {},
            onAddLibro = { },
        )
    }
}
