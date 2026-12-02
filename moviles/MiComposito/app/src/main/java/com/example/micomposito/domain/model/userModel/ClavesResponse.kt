package com.example.primeraapp.domain.model.userModel

import com.example.micomposito.domain.DomainConstantes
import com.google.gson.annotations.SerializedName



data class ClavesResponse(
    @SerializedName(DomainConstantes.SUCCESS)
    val success: Boolean,

    @SerializedName(DomainConstantes.MESSAGE)
    val message: String,

    @SerializedName(DomainConstantes.REGISTRADA)
    val registrada: Boolean = false
)

data class RegistrarClavePublicaRequest(
    val publicKey: String,
    val publicKeySignature: String
)
