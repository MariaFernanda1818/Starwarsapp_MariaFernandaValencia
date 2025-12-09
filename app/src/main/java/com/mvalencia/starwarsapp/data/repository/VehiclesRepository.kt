package com.mvalencia.starwarsapp.data.repository

import com.mvalencia.starwarsapp.data.model.Vehicle
import com.mvalencia.starwarsapp.data.remote.VehiclesApi
import com.mvalencia.starwarsapp.utils.RetrofitProvider
import com.mvalencia.starwarsapp.utils.RetrofitProvider.extractIdFromUrl

class VehiclesRepository(
    private val api: VehiclesApi = RetrofitProvider.createService()
) {

    suspend fun getVehicles(): List<Vehicle> {
        val response = api.getVehicles()
        return response.results.map { dto ->
            val id = extractIdFromUrl(dto.url)
            Vehicle(
                id = id,
                name = dto.name,
                model = dto.model,
                manufacturer = dto.manufacturer
            )
        }
    }
}
