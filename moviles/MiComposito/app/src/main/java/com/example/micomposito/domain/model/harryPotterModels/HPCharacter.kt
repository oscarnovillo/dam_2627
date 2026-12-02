package com.example.primeraapp.domain.model.harryPotterModels


import com.example.micomposito.domain.DomainConstantes
import com.google.gson.annotations.SerializedName

data class HPCharacter(
    @SerializedName(DomainConstantes.ID)
    val id: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_NAME)
    val name: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_ALTERNATES)
    val alternateNames: List<String> = emptyList(),

    @SerializedName(DomainConstantes.NAMED_SPECIES)
    val species: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_GENDER)
    val gender: String = DomainConstantes.MALE,

    @SerializedName(DomainConstantes.NAMED_HOUSE)
    val house: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_DATE_OF_BIRTH)
    val dateOfBirth: String? = null,

    @SerializedName(DomainConstantes.NAMED_YEAR_OF_BIRTH)
    val yearOfBirth: Int? = null,

    @SerializedName(DomainConstantes.NAMED_WIZARD)
    val wizard: Boolean = true,

    @SerializedName(DomainConstantes.NAMED_ANCESTRY)
    val ancestry: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_EYE_COLOUR)
    val eyeColour: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_HAIR_COLOUR)
    val hairColour: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_WAND)
    val wand: Wand = Wand(),

    @SerializedName(DomainConstantes.NAMED_PATRONUS)
    val patronus: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_HOGWARTS_STUDENT)
    val hogwartsStudent: Boolean = false,

    @SerializedName(DomainConstantes.NAMED_HOGWARTS_STAFF)
    val hogwartsStaff: Boolean = false,

    @SerializedName(DomainConstantes.NAMED_ACTOR)
    val actor: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_ALTERNATE_ACTORS)
    val alternateActors: List<String> = emptyList(),

    @SerializedName(DomainConstantes.NAMED_ALIVE)
    val alive: Boolean = true,

    @SerializedName(DomainConstantes.NAMED_IMAGE)
    val image: String = DomainConstantes.EMPTY
)

data class Wand(
    @SerializedName(DomainConstantes.NAMED_WOOD)
    val wood: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_CORE)
    val core: String = DomainConstantes.EMPTY,

    @SerializedName(DomainConstantes.NAMED_LENGTH)
    val length: Double? = null
)

