package com.mvalencia.starwarsapp.data.remote

import com.mvalencia.starwarsapp.data.model.response.VehiclesResponse
import com.mvalencia.starwarsapp.utils.Constants.VEHICLES
import retrofit2.http.GET

interface VehiclesApi {

    @GET(VEHICLES)
    suspend fun getVehicles(): VehiclesResponse
}