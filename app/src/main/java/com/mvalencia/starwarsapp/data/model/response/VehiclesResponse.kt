package com.mvalencia.starwarsapp.data.model.response

import com.mvalencia.starwarsapp.data.model.dto.VehicleDto

data class VehiclesResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<VehicleDto>
)