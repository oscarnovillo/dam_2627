package com.example.primeraapp.data.remote.api

import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.domain.model.secretModels.*
import retrofit2.http.*

interface SecretsApi {

    @GET(DataConstantes.API_SECRETS)
    suspend fun getSecrets(): SecretosListResponse

    @GET(DataConstantes.API_SECRETS_ID)
    suspend fun getSecretById(
        @Path(DataConstantes.ID) id: Long
    ): SecretoDTO

    @POST(DataConstantes.API_SECRETS)
    suspend fun createSecret(
        @Body request: CrearSecretoRequest
    ): SecretoResponse

    @DELETE(DataConstantes.API_SECRETS_ID)
    suspend fun deleteSecret(
        @Path(DataConstantes.ID) id: Long
    )

    @POST(DataConstantes.API_SECRETS_SHARE)
    suspend fun shareSecret(
        @Path(DataConstantes.SECRET_ID) secretId: Long,
        @Body request: CompartirSecretoRequest
    ): GenericResponse

    @DELETE(DataConstantes.API_SECRETS_STOP_SHARE)
    suspend fun stopSharingSecret(
        @Path(DataConstantes.SECRET_ID) secretId: Long,
        @Path(DataConstantes.USUARIO_ID) userId: Long
    ): GenericResponse


    @GET(DataConstantes.API_PUBLIC_KEY)
    suspend fun getUserPublicKey(
        @Path(DataConstantes.USER_ID) userId: Long
    ): PublicKeyResponse

}
