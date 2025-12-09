package com.mvalencia.starwarsapp.data.remote

import com.mvalencia.starwarsapp.data.model.dto.FilmDto
import com.mvalencia.starwarsapp.data.model.response.FilmsResponse
import com.mvalencia.starwarsapp.utils.Constants.FILMS
import com.mvalencia.starwarsapp.utils.Constants.FILM_DETAIL
import com.mvalencia.starwarsapp.utils.Constants.PARAM_ID
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url

interface FilmsApi {

    @GET(FILMS)
    suspend fun getFilms(): FilmsResponse

    @GET(FILM_DETAIL)
    suspend fun getFilmDetail(
        @Path(PARAM_ID) id: Int
    ): FilmDto

    @GET
    suspend fun getFilmByUrl(
        @Url url: String
    ): FilmDto
}