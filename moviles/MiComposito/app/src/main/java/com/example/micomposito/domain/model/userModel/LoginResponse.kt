package com.example.primeraapp.domain.model.userModel

data class LoginResponse(
    val token: String?,
    val refreshToken: String?,
    val usuario: UsuarioDTO?,
    val nombre: String?,
    val email: String?,
    val message: String
)

data class UsuarioDTO(
    val id: Long,
    val username: String,
    val role: String? = null,
    val nombre: String? = null,
    val email: String? = null
)

