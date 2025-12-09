package com.mvalencia.starwarsapp.data.repository

import com.mvalencia.starwarsapp.data.model.Starship
import com.mvalencia.starwarsapp.data.remote.StarshipsApi
import com.mvalencia.starwarsapp.utils.RetrofitProvider
import com.mvalencia.starwarsapp.utils.RetrofitProvider.extractIdFromUrl

class StarshipsRepository(
    private val api: StarshipsApi = RetrofitProvider.createService()
) {

    suspend fun getStarships(): List<Starship> {
        val response = api.getStarships()
        return response.results.map { dto ->
            val id = extractIdFromUrl(dto.url)
            Starship(
                id = id,
                name = dto.name,
                model = dto.model,
                manufacturer = dto.manufacturer
            )
        }
    }
}
