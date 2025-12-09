package com.mvalencia.starwarsapp.data.remote

import com.mvalencia.starwarsapp.data.model.dto.PersonDetailDto
import com.mvalencia.starwarsapp.data.model.response.PeopleResponse
import com.mvalencia.starwarsapp.utils.Constants.PARAM_ID
import com.mvalencia.starwarsapp.utils.Constants.PEOPLE
import com.mvalencia.starwarsapp.utils.Constants.PERSON_DETAIL
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url

interface PeopleApi {

    @GET(PEOPLE)
    suspend fun getPeople(): PeopleResponse

    @GET(PERSON_DETAIL)
    suspend fun getPersonDetail(
        @Path(PARAM_ID) id: Int
    ): PersonDetailDto

    @GET
    suspend fun getPersonByUrl(
        @Url url: String
    ): PersonDetailDto
}