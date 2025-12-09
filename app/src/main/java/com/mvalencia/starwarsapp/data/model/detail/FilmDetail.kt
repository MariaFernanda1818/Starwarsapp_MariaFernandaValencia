package com.mvalencia.starwarsapp.data.model.detail

data class FilmDetail(
    val id: Int,
    val title: String,
    val episodeNumber: Int,
    val releaseDate: String,
    val openingCrawl: String,
    val director: String,
    val producer: String,
    val mainCharacters: List<String>
)