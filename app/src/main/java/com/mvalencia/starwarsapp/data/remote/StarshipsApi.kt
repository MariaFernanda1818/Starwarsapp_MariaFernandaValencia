package com.mvalencia.starwarsapp.data.remote

import com.mvalencia.starwarsapp.data.model.response.StarshipsResponse
import com.mvalencia.starwarsapp.utils.Constants.STARSHIPS
import retrofit2.http.GET

interface StarshipsApi {

    @GET(STARSHIPS)
    suspend fun getStarships(): StarshipsResponse
}