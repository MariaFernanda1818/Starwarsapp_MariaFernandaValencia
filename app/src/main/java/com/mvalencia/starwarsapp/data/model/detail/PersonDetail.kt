package com.mvalencia.starwarsapp.data.model.detail

data class PersonDetail(
    val id: Int,
    val name: String,
    val height: String,
    val mass: String,
    val gender: String,
    val homeworldName: String,
    val filmTitles: List<String>
)