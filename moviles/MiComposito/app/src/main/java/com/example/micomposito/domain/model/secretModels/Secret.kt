package com.example.primeraapp.domain.model.secretModels

import com.example.micomposito.domain.DomainConstantes
import com.example.primeraapp.domain.model.userModel.UsuarioDTO
import com.google.gson.annotations.SerializedName


data class SecretoDTO(
    @SerializedName(DomainConstantes.SECRET_ID)
    val id: Long = DomainConstantes.EMPTY_LONG,

    @SerializedName(DomainConstantes.SECRET_TITLE)
    val titulo: String,

    @SerializedName(DomainConstantes.SECRET_CONTENT)
    val contenido: String,

    @SerializedName(DomainConstantes.SECRET_SYMMETRIC_KEY)
    val claveSimetricaCifrada: String,

    @SerializedName(DomainConstantes.SECRET_AUTHOR_ID)
    val autorId: Long,

    @SerializedName(DomainConstantes.SECRET_AUTHOR_NAME)
    val autorNombre: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.SECRET_CREATION_DATE)
    val fechaCreacion: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.SECRET_SIGNATURE_VALID)
    val firmaValida: Boolean = false,

    @SerializedName(DomainConstantes.SECRET_SHARED_USERS)
    val usuariosCompartidos: List<UsuarioDTO> = emptyList()
)

data class CrearSecretoRequest(
    @SerializedName(DomainConstantes.SECRET_TITLE)
    val titulo: String,

    @SerializedName(DomainConstantes.SECRET_ENCRYPTED_CONTENT)
    val contenidoCifrado: String,

    @SerializedName(DomainConstantes.SECRET_SYMMETRIC_KEY)
    val claveSimetricaCifrada: String
)

data class CompartirSecretoRequest(
    @SerializedName(DomainConstantes.SECRET_RECIPIENT_ID)
    val usuarioDestinatarioId: Long,

    @SerializedName(DomainConstantes.SECRET_RECIPIENT_KEY)
    val claveSimetricaCifradaParaDestinatario: String
)

data class SecretoResponse(
    @SerializedName(DomainConstantes.SUCCESS)
    val success: Boolean,

    @SerializedName(DomainConstantes.MESSAGE)
    val message: String,

    @SerializedName(DomainConstantes.SECRET_ID)
    val secretoId: Long? = null
)

data class SecretosListResponse(
    @SerializedName(DomainConstantes.SUCCESS)
    val success: Boolean,

    @SerializedName(DomainConstantes.SECRET_LIST)
    val secretos: List<SecretoDTO>
)

data class GenericResponse(
    @SerializedName(DomainConstantes.SUCCESS)
    val success: Boolean,

    @SerializedName(DomainConstantes.MESSAGE)
    val message: String
)
data class PublicKeyResponse(
    val userId: Long,
    val publicKey: String,
    @SerializedName(DomainConstantes.PUBLIC_SIGNATURE)
    val publicKeySignature: String
)

