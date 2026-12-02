package com.example.primeraapp.domain.model.userModel

data class RegistroRequest(
    val username: String,
    val password: String,
    val email: String,
    val nombre: String,
    val publicKey: String? = null,
    val publicKeySignature : String? = null
)
