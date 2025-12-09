package com.mvalencia.starwarsapp.data.model.response

import com.mvalencia.starwarsapp.data.model.dto.PlanetDto

data class PlanetsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<PlanetDto>
)