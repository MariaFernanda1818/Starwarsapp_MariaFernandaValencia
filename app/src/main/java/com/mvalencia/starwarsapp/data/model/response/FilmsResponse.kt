package com.mvalencia.starwarsapp.data.model.response

import com.mvalencia.starwarsapp.data.model.dto.FilmDto

data class FilmsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<FilmDto>
)