package com.mvalencia.starwarsapp.data.model.dto

data class PersonDetailDto(
    val name: String,
    val height: String,
    val mass: String,
    val gender: String,
    val homeworld: String,
    val films: List<String>
)