package com.example.primeraapp.data.repositories

import android.util.Log
import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.data.commons.ErrorHandler
import com.example.primeraapp.data.commons.NetworkResult
import com.example.primeraapp.data.remote.api.HarryPotterRest
import com.example.primeraapp.data.remote.api.JsonPlaceholderApi
import com.example.primeraapp.domain.model.harryPotterModels.HPCharacter
import com.example.micomposito.domain.model.harryPotterModels.toDTO
import retrofit2.HttpException
import javax.inject.Inject

class HPRepository @Inject constructor(
    private val harryPotterApi: HarryPotterRest,
    private val jsonPlaceholderApi: JsonPlaceholderApi
) {

    suspend fun getCharacters(): NetworkResult<List<HPCharacter>> {
        return try {
            val response = harryPotterApi.getAllCharacters()
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun getCharacterById(id: String): NetworkResult<HPCharacter> {
        return try {
            val response = harryPotterApi.getCharacterById(id)
            if (response.isNotEmpty()) {
                NetworkResult.Success(response.first())
            } else {
                NetworkResult.Error(DataConstantes.CHARACTER_NOT_FOUND)
            }
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun createCharacter(character: HPCharacter): NetworkResult<HPCharacter> {
        return try {
            val dto = character.toDTO()
            jsonPlaceholderApi.createCharacter(dto)
            NetworkResult.Success(character)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun updateCharacter(id: String, character: HPCharacter): NetworkResult<HPCharacter> {
        return try {
            val dto = character.toDTO()
            try {
                jsonPlaceholderApi.updateCharacter(id, dto)
                NetworkResult.Success(dto)
            } catch (e: HttpException) {
                Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
                NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
            }
            NetworkResult.Success(character)
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun deleteCharacter(id: String): NetworkResult<Unit> {
        return try {
            jsonPlaceholderApi.deleteCharacter(id)
            NetworkResult.Success(Unit)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }
}