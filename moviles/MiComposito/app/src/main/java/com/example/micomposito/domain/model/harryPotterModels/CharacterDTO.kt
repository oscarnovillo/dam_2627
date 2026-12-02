package com.example.micomposito.domain.model.harryPotterModels


import com.example.micomposito.domain.DomainConstantes
import com.example.primeraapp.domain.model.harryPotterModels.HPCharacter
import com.google.gson.annotations.SerializedName


data class CharacterDTO(
    @SerializedName(DomainConstantes.ID)
    val id: String,

    @SerializedName(DomainConstantes.TITLE)
    val title: String,

    @SerializedName(DomainConstantes.BODY)
    val body: String,

    @SerializedName(DomainConstantes.USER_ID)
    val userId: Int = DomainConstantes.USER_ID_INT
)


fun HPCharacter.toDTO(): CharacterDTO {
    val bodyText = buildString {
        append(DomainConstantes.NAME).append(name).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.SPECIES).append(species).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.GENDER).append(gender).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.HOUSE).append(house).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.DATE_OF_BIRTH).append(dateOfBirth ?: DomainConstantes.UNKNOWN).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.WIZARD).append(wizard).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.ANCESTRY).append(ancestry).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.PATRONUS).append(patronus).append(DomainConstantes.SALTO_LINEA)
        append(DomainConstantes.ACTOR).append(actor)
    }

    return CharacterDTO(
        id = id,
        title = name,
        body = bodyText,
        userId = DomainConstantes.USER_ID_INT
    )
}


