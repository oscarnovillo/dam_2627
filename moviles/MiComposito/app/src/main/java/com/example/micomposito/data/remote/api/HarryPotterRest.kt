package com.example.primeraapp.data.remote.api

import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.domain.model.harryPotterModels.HPCharacter
import retrofit2.http.GET
import retrofit2.http.Path


interface HarryPotterRest {
    @GET(value = DataConstantes.CHARACTERS)
    suspend fun getAllCharacters(): List<HPCharacter>

    @GET(value = DataConstantes.CHARACTER_ID)
    suspend fun getCharacterById(@Path(DataConstantes.ID) id: String): List<HPCharacter>

}