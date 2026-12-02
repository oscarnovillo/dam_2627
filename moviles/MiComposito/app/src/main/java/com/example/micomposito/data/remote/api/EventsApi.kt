package com.example.primeraapp.data.remote.api

import com.example.primeraapp.data.commons.DataConstantes
import com.example.micomposito.domain.model.eventModels.Event
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface EventsApi {
    @GET(DataConstantes.API_EVENTS)
    suspend fun getEvents(): List<Event>

    @GET(DataConstantes.API_EVENTS_ID)
    suspend fun getEventoById(
        @Path(DataConstantes.ID) id: Long
    ): Event

    @POST(DataConstantes.API_EVENTS)
    suspend fun crearEvento(
        @Body event: Event
    ): Event

    @PUT(DataConstantes.API_EVENTS_UPDATE)
    suspend fun actualizarEvento(
        @Path(DataConstantes.ID) id: Long,
        @Body event: Event
    ): Event

    @DELETE(DataConstantes.API_EVENTS_DELETE)
    suspend fun eliminarEvento(
        @Path(DataConstantes.ID) id: Long
    )
}