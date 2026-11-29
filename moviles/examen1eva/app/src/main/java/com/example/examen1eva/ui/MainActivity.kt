package com.example.examen1eva.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen1eva.di.CrearObjetos
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona
import com.example.examen1eva.ui.screens.BibliotecaScreenContent
import com.example.examen1eva.ui.theme.BibliotecaTheme
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BibliotecaTheme {
                BibliotecaScreen()
            }
        }
    }
}

@Composable
fun BibliotecaScreen(

    viewModel: MainViewModel = viewModel(
        factory = MainViewModelFactory(
            cargarPersonasUseCase = CrearObjetos.cargarPersonasUseCase(),
            cargarLibrosUseCase = CrearObjetos.cargarLibrosUseCase(),
            borrarPersonaUseCase = CrearObjetos.borrarPersonaUseCase(),
            addLibroToPersonaUseCase = CrearObjetos.addLibroToPersonaUseCase(),
            borrarLibroUserCase = CrearObjetos.borrarLibroUseCase(),
            changeLibroLeidoUseCase = CrearObjetos.changeLibroLeidoUseCase()
        )
    )
) {


    val state by viewModel.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(state.mensaje) {
        state.mensaje?.let { mensaje ->
            scope.launch {
                snackbarHostState.showSnackbar(mensaje)
            }
            viewModel.limpiarError()
        }
    }

    BibliotecaScreenContent(
        state = state,
        snackbarHostState = snackbarHostState,
        onSeleccionarPersona = { id ->
            viewModel.seleccionarPersona(id)
        },
        onBorrarPersona = { id ->
            viewModel.onBorrarPersona(id)
        },
        onChangeLibro = { libro ->
            viewModel.onChangeLibro(libro)
        },
        onBorrarLibro = { libro ->
            viewModel.onBorrarLibro(libro,state.personaSeleccionada)
        },
        onChangeLibroLeido = { libro ->
            viewModel.onChangeLibroLeido(libro,state.personaSeleccionada)
        },
        onAddLibro = { libro ->
            viewModel.onAddLibro(libro,state.personaSeleccionada)

        }
    )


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
                        nombre = "Juan",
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
                personaSeleccionada = Persona(id = 2, nombre = "Pedro", libros = emptyList()),

                libroNuevo = Libro()
            ),
            snackbarHostState = SnackbarHostState(),
            onSeleccionarPersona = {},
            onBorrarPersona = {},
            onChangeLibro = {},
            onChangeLibroLeido = {},
            onAddLibro = {},
            onBorrarLibro = {},
        )
    }
}
