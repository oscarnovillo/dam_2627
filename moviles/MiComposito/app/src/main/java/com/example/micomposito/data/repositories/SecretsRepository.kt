package com.example.primeraapp.data.repositories

import android.util.Log
import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.data.commons.ErrorHandler
import com.example.primeraapp.data.commons.NetworkResult
import com.example.primeraapp.data.remote.api.SecretsApi
import com.example.primeraapp.domain.model.secretModels.*
import retrofit2.HttpException
import javax.inject.Inject

class SecretsRepository @Inject constructor(
    private val secretsApi: SecretsApi
) {
    suspend fun getSecrets(): NetworkResult<List<SecretoDTO>> {
        return try {
            val response = secretsApi.getSecrets()
            if (response.success) {
                NetworkResult.Success(response.secretos)
            } else {
                NetworkResult.Error(DataConstantes.ERROR_OBTENER_SECRETOS)
            }
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun getSecretById(id: Long): NetworkResult<SecretoDTO> {
        return try {
            val response = secretsApi.getSecretById(id)
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun createSecret(request: CrearSecretoRequest): NetworkResult<SecretoResponse> {
        return try {
            val response = secretsApi.createSecret(request)
            if (response.success) {
                NetworkResult.Success(response)
            } else {
                NetworkResult.Error(response.message)
            }
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun deleteSecret(id: Long): NetworkResult<Unit> {
        return try {
            secretsApi.deleteSecret(id)
            NetworkResult.Success(Unit)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun shareSecret(secretId: Long, request: CompartirSecretoRequest): NetworkResult<GenericResponse> {
        return try {
            val response = secretsApi.shareSecret(secretId, request)
            if (response.success) {
                NetworkResult.Success(response)
            } else {
                NetworkResult.Error(response.message)
            }
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun stopSharingSecret(secretId: Long, userId: Long): NetworkResult<GenericResponse> {
        return try {
            val response = secretsApi.stopSharingSecret(secretId, userId)
            if (response.success) {
                NetworkResult.Success(response)
            } else {
                NetworkResult.Error(response.message)
            }
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

        suspend fun getUserPublicKey(userId: Long): NetworkResult<PublicKeyResponse> {
        return try {
            val response = secretsApi.getUserPublicKey(userId)
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_SECRETS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }
}
