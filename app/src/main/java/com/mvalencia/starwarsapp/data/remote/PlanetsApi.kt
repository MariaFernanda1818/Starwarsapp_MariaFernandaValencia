package com.mvalencia.starwarsapp.data.remote

import com.mvalencia.starwarsapp.data.model.dto.PlanetDto
import com.mvalencia.starwarsapp.data.model.response.PlanetsResponse
import com.mvalencia.starwarsapp.utils.Constants.PLANETS
import retrofit2.http.GET
import retrofit2.http.Url

interface PlanetsApi {

    @GET(PLANETS)
    suspend fun getPlanets(): PlanetsResponse

    @GET
    suspend fun getPlanetByUrl(
        @Url url: String
    ): PlanetDto
}