package com.mvalencia.starwarsapp.data.model.response

import com.mvalencia.starwarsapp.data.model.dto.StarshipDto

data class StarshipsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<StarshipDto>
)