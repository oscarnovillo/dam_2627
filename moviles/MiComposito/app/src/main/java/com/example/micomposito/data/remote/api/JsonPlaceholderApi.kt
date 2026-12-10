package com.example.primeraapp.data.remote.api

import com.example.micomposito.domain.model.Post
import com.example.primeraapp.data.commons.DataConstantes
import com.example.micomposito.domain.model.harryPotterModels.CharacterDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path


interface JsonPlaceholderApi {


    @GET("posts")
    suspend fun nombreBonitoParaQSeVeaBienLoQueSeHace() : List<Post>

    @GET("posts")
    suspend fun nombreBonitoParaQSeVeaBienLoQueSeHaceConResponseParaControlarMejorlaRespuesta() : Response<List<Post>>

    @POST(DataConstantes.POSTS)
    suspend fun createCharacter(@Body character: CharacterDTO): CharacterDTO

    @PUT(DataConstantes.POSTS_ID)
    suspend fun updateCharacter(@Path(DataConstantes.ID) id: String, @Body character: CharacterDTO): CharacterDTO

    @DELETE(DataConstantes.POSTS_ID)
    suspend fun deleteCharacter(@Path(DataConstantes.ID) id: String)

}

