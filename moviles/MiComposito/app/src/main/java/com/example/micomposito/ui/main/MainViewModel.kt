package com.example.micomposito.ui.main

import android.util.Log
import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.micomposito.domain.usecases.BorrarPirataUseCase
import com.example.micomposito.domain.model.Pirata
import com.example.micomposito.domain.usecases.GetJsonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val borraPirataUseCase: BorrarPirataUseCase,
    private val jsonUseCase: GetJsonUseCase,

    ): ViewModel() {

    init {
        cargarPosts()
    }

    fun cargarPosts()
    {
        viewModelScope.launch {
            val posts = jsonUseCase.invoke()

            posts.onSuccess { posts ->
                Log.i("OSCARRRR","cargado "+posts.size)
            }.onFailure {
                Log.i("OSCARRRR","cargado ${it.message}")
            }
            if (posts.isSuccess)
            {
                Log.i("OSCARRRR","cargado "+posts.getOrNull()?.size)
            }
            else{
                Log.i("OSCARRRR","error ")

            }



        }
    }
    fun onBorrarPirata(pirata: Pirata) {

        _state.update {
            it.copy(
                piratas = borraPirataUseCase(piratas = _state.value.piratas,nombre = pirata.nombre),
                error = "probando ${pirata.nombre}"
            )
        }
    }

    fun onAddPirata() {
        Pirata(apellido = _state.value.textStatePirata.text as String, nombre = "")
    }

    fun onChangePirata(pirata: Pirata) {
        viewModelScope.launch {
//            _state.update { it.copy(loading = true) }
//            delay(4000.milliseconds)

            _state.update {
                it.copy(
                    texto = pirata.nombre, pirata = pirata, loading = false
                )
            }
        }
    }

    fun limpiarError() {
        _state.update {
            it.copy(
                error = null
            )
        }
    }

    private val _state = MutableStateFlow(
        MainState(
            textStatePirata = TextFieldState("Monkey D."),
            pirata = Pirata("luffy", "Monkey D.")
        )
    )

    val state: StateFlow<MainState> = _state.asStateFlow()



}