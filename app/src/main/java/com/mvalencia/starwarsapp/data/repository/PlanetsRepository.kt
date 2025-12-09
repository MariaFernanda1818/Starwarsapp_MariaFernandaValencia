package com.mvalencia.starwarsapp.data.repository

import com.mvalencia.starwarsapp.data.model.Planet
import com.mvalencia.starwarsapp.data.remote.PlanetsApi
import com.mvalencia.starwarsapp.utils.RetrofitProvider
import com.mvalencia.starwarsapp.utils.RetrofitProvider.extractIdFromUrl

class PlanetsRepository(
    private val api: PlanetsApi = RetrofitProvider.createService()
) {

    suspend fun getPlanets(): List<Planet> {
        val response = api.getPlanets()
        return response.results.map { dto ->
            val id = extractIdFromUrl(dto.url)
            Planet(
                id = id,
                name = dto.name,
                climate = dto.climate,
                population = dto.population
            )
        }
    }
}
