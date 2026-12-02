package com.example.primeraapp.data.repositories

import com.example.primeraapp.data.commons.ErrorHandler
import com.example.primeraapp.data.commons.NetworkResult
import com.example.primeraapp.data.remote.api.EventsApi
import com.example.micomposito.domain.model.eventModels.Event
import retrofit2.HttpException
import javax.inject.Inject
import android.util.Log
import com.example.primeraapp.data.commons.DataConstantes


class EventsRepository @Inject constructor(
    private val eventsApi: EventsApi
) {
    suspend fun getEvents(): NetworkResult<List<Event>> {
        return try {
            val response = eventsApi.getEvents()
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun getEventById(id: Long): NetworkResult<Event> {
        return try{
            val response = eventsApi.getEventoById(id)
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun crearEvento(event: Event): NetworkResult<Event> {
        return try{
            val response = eventsApi.crearEvento(event)
            NetworkResult.Success(response)
        } catch (e : HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun actualizarEvento(id: Long, event: Event): NetworkResult<Event> {
        return try{
            val response = eventsApi.actualizarEvento(id, event)
            NetworkResult.Success(response)
        } catch (e : HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }

    suspend fun eliminarEvento(id: Long): NetworkResult<Unit> {
        return try {
            eventsApi.eliminarEvento(id)
            NetworkResult.Success(Unit)
        } catch (e : HttpException) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }
}