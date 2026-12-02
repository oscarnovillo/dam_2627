package com.example.primeraapp.ui.secrets.addSecret

sealed interface AddSecretIntent {
    data class OnTitleChange(val title: String) : AddSecretIntent
    data class OnContentChange(val content: String) : AddSecretIntent
    object OnSaveClick : AddSecretIntent
}

