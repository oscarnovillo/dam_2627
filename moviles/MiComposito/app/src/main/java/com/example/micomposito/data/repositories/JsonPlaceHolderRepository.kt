package com.example.micomposito.data.repositories

import android.util.Log
import com.example.micomposito.domain.model.Post
import com.example.micomposito.data.modelo.toModel
import com.example.micomposito.data.modelo.toModelData

import com.example.primeraapp.data.commons.DataConstantes
import com.example.primeraapp.data.commons.ErrorHandler
import com.example.primeraapp.data.commons.NetworkResult
import com.example.primeraapp.data.remote.api.EventsApi
import com.example.primeraapp.data.remote.api.JsonPlaceholderApi
import com.example.primeraapp.domain.model.harryPotterModels.HPCharacter
import retrofit2.HttpException
import javax.inject.Inject

class JsonPlaceHolderRepository @Inject constructor(
    private val jsonApi: JsonPlaceholderApi
) {

    suspend fun getPosts(): Result<List<Post>> {
        return try {
            val i = 0


            Result.success(jsonApi.nombreBonitoParaQSeVeaBienLoQueSeHace().map{ post -> post.toModel()})
            //NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.e(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            Result.failure(e)
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            Result.failure(e)
        }
    }

    suspend fun getPostsResponse(): Result<List<Post>> {
         try {
            val i = 0
            var response = jsonApi.nombreBonitoParaQSeVeaBienLoQueSeHaceConResponseParaControlarMejorlaRespuesta()

            return  Result.success(response.body()!!.map{post -> post.toModel()})

            //NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.e(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            return Result.failure(e)
        } catch (e: Exception) {
            Log.d(DataConstantes.TAG_EVENTS_REPOSITORY, String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            return Result.failure(e)
        }
    }


}