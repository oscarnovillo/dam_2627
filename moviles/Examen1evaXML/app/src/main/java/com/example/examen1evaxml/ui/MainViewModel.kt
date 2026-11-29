package com.example.examen1eva.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.examen1eva.domain.modelo.Libro
import com.example.examen1eva.domain.modelo.Persona
import com.example.examen1eva.domain.usercases.libros.AddLibroToPersonaUseCase
import com.example.examen1eva.domain.usercases.libros.BorrarLibroUserCase
import com.example.examen1eva.domain.usercases.libros.CargarLibrosUseCase
import com.example.examen1eva.domain.usercases.libros.ChangeLibroLeidoUseCase
import com.example.examen1eva.domain.usercases.personas.BorrarPersonaUseCase
import com.example.examen1eva.domain.usercases.personas.CargarPersonasUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel(

    private val cargarPersonasUseCase: CargarPersonasUseCase,
    private val cargarLibrosUseCase: CargarLibrosUseCase,
    private val borrarPersonaUseCase: BorrarPersonaUseCase,
    private val addLibroToPersonaUseCase: AddLibroToPersonaUseCase,
    private val borrarLibroUserCase: BorrarLibroUserCase,
    private val changeLibroLeidoUseCase: ChangeLibroLeidoUseCase,

    ) : ViewModel()
 {

    private val _state = MutableStateFlow(MainState(
        libroNuevo = Libro(),
    ))

    val state :StateFlow<MainState> = _state.asStateFlow()

    init {
        onCargarPersonas()
    }


    fun onCargarPersonas() {
        _state.update { _state.value.copy(personas = cargarPersonasUseCase.cargarPersonas()) }
    }

    fun limpiarError() {
        _state.update { _state.value.copy(mensaje = null) }

    }
     fun noLimpiarFomulario() {
         _state.update { _state.value.copy(limpiarFormulario = false) }

     }

    fun seleccionarPersona(persona: Persona) {
        if (_state.value.personaSeleccionada?.id == persona.id) {
            _state.update { _state.value.copy(personaSeleccionada = null, libros = emptyList()) }
        } else {
            _state.update { _state.value.copy(personaSeleccionada = persona,
                libros = cargarLibrosUseCase.cargarLibros(persona.id),) }
        }
    }
    fun onBorrarPersona(id: Int?) {
        if (id !=null){
            if (borrarPersonaUseCase.invoke(id)) {
                _state.update { _state.value.copy(personas = cargarPersonasUseCase.cargarPersonas()) }
            } else {
                _state.update { _state.value.copy(mensaje = "No se puede borrar la persona, tiene libros asociados") }
            }
        }else {
            _state.update { _state.value.copy(mensaje = "No se puede borrar la persona, no hay persona seleccionada") }
        }

    }

    fun onAddLibro(libro: Libro,persona:Persona?) {
        if (persona == null)
        {
            _state.update { _state.value.copy(mensaje = "No se puede añadir un libro sin seleccionar una persona") }
        } else {
            addLibroToPersonaUseCase.invoke(libro, persona)
            _state.update { _state.value.copy(libroNuevo = Libro(),
                personas= cargarPersonasUseCase.cargarPersonas(),
                libros = cargarLibrosUseCase.cargarLibros(persona.id),
                limpiarFormulario = true,) }
        }

    }


     fun onChangeLibroLeido(libro: Libro) {
            val persona = _state.value.personaSeleccionada
            if (persona != null) {
                val libroActualizado = changeLibroLeidoUseCase.invoke(libro, persona.id)
                _state.update { _state.value.copy(libros = cargarLibrosUseCase.cargarLibros(persona.id)) }
            } else {
                _state.update { _state.value.copy(mensaje = "No se puede cambiar el estado de un libro sin seleccionar una persona") }
            }

     }

     fun onBorrarLibro(libro: Libro) {
         val persona = _state.value.personaSeleccionada
         if (persona != null) {
             borrarLibroUserCase.invoke(libro.id, persona.id)
             _state.update { _state.value.copy(libroNuevo = Libro(),
                 personas= cargarPersonasUseCase.cargarPersonas(),
                 libros = cargarLibrosUseCase.cargarLibros(persona.id),) }
         } else {
             _state.update { _state.value.copy(mensaje = "No se puede borrar un libro sin seleccionar una persona") }
         }
     }

     fun onLibroSeleccionado(libro: Libro) {

         _state.update { _state.value.copy(libroSeleccionadoId = libro.id) }
     }


 }
class MainViewModelFactory(
    private val cargarPersonasUseCase: CargarPersonasUseCase,
    private val cargarLibrosUseCase: CargarLibrosUseCase,
    private val borrarPersonaUseCase: BorrarPersonaUseCase,
    private val addLibroToPersonaUseCase: AddLibroToPersonaUseCase,
    private val borrarLibroUserCase: BorrarLibroUserCase,
    private val changeLibroLeidoUseCase: ChangeLibroLeidoUseCase,

    ) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(cargarPersonasUseCase,
                cargarLibrosUseCase,
                borrarPersonaUseCase,
                addLibroToPersonaUseCase,
                borrarLibroUserCase,
                changeLibroLeidoUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}