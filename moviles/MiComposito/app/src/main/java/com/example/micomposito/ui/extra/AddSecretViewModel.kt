package com.example.primeraapp.ui.secrets.addSecret

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddSecretViewModel @Inject constructor(

) : ViewModel() {


    fun handleIntent(intent: AddSecretIntent) {
        when (intent) {
            is AddSecretIntent.OnTitleChange -> {
//                _state.update { it.copy(title = intent.title, error = null) }
            }

            is AddSecretIntent.OnContentChange -> {
//                _state.update { it.copy(content = intent.content, error = null) }
            }

            is AddSecretIntent.OnSaveClick -> createSecret()
        }
    }

    private fun createSecret() {
        viewModelScope.launch {
//            val title = _state.value.title.trim()
//            val content = _state.value.content.trim()
//
//            if (title.isEmpty()) {
//                _events.send(UIEvent.ShowSnackbar(Constantes.TITLE_REQUIRED))
//                return@launch
//            }
//
//            if (content.isEmpty()) {
//                _events.send(UIEvent.ShowSnackbar(Constantes.CONTENT_REQUIRED))
//                return@launch
//            }
//
//            _state.update { it.copy(isLoading = true, error = null) }
//
//            try {
//                if (!cryptoManager.hasKeyPair()) {
//                    Log.e(Constantes.TAG_ADD_SECRET_VIEWMODEL, Constantes.NO_LOCAL_KEYS)
//                    cryptoManager.generateKeyPairIfNeeded()
//                    Log.d(Constantes.TAG_ADD_SECRET_VIEWMODEL, Constantes.KEYS_GENERATED)
//                }
//
//                val encryptedData = cryptoManager.encryptSecret(content)
//
//                val request = CrearSecretoRequest(
//                    titulo = title,
//                    contenidoCifrado = encryptedData.encryptedContent,
//                    claveSimetricaCifrada = encryptedData.encryptedAESKey)
//
//                when (val result = addSecretUsecase(request)) {
//                    is NetworkResult.Success -> {
//                        _state.update { it.copy(isLoading = false) }
//                        _events.send(UIEvent.ShowSnackbar(Constantes.SECRET_CREATED_SUCCESS))
//                        _events.send(UIEvent.Navigate(Constantes.NAVIGATE_LIST_SECRETS))
//                    }
//                    is NetworkResult.Error -> {
//                        _state.update {
//                            it.copy(
//                                isLoading = false,
//                                error = result.message
//                            )
//                        }
//                        _events.send(UIEvent.ShowSnackbar(result.message))
//                    }
//                    is NetworkResult.Loading -> {
//                        _state.update { it.copy(isLoading = true) }
//                    }
//                }
//            } catch (e: Exception) {
//                Log.e(Constantes.TAG_ADD_SECRET_VIEWMODEL, Constantes.ERROR_CREATE_SECRET + ": ${e.message}", e)
//                _state.update {
//                    it.copy(
//                        isLoading = false,
//                        error = e.message ?: Constantes.ERROR_CREATE_SECRET
//                    )
//                }
//                _events.send(UIEvent.ShowSnackbar(e.message ?: Constantes.ERROR_CREATE_SECRET))
//            }
//        }
        }
    }
}