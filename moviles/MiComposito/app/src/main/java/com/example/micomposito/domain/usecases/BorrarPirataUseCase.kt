package com.example.micomposito.domain.usecases

import com.example.micomposito.domain.model.Pirata
import jakarta.inject.Inject

class BorrarPirataUseCase @Inject constructor() {

    operator fun invoke(piratas: List<Pirata>, nombre:String) =


        piratas.filterNot { elemento -> elemento.nombre == nombre }

}