package com.example.micomposito.domain.usecases

import com.example.micomposito.data.repositories.JsonPlaceHolderRepository
import jakarta.inject.Inject

class GetJsonUseCase @Inject constructor(
    private val json: JsonPlaceHolderRepository
) {


    suspend operator fun invoke() = json.getPosts()

}