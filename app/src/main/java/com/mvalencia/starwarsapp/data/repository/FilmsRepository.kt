package com.mvalencia.starwarsapp.data.repository

import com.mvalencia.starwarsapp.data.model.Film
import com.mvalencia.starwarsapp.data.model.detail.FilmDetail
import com.mvalencia.starwarsapp.data.remote.FilmsApi
import com.mvalencia.starwarsapp.data.remote.PeopleApi
import com.mvalencia.starwarsapp.utils.RetrofitProvider
import com.mvalencia.starwarsapp.utils.RetrofitProvider.extractIdFromUrl

class FilmsRepository(
    private val api: FilmsApi = RetrofitProvider.createService(),
    private val apiPersona: PeopleApi = RetrofitProvider.createService()
) {

    suspend fun getFilms(): List<Film> {
        val response = api.getFilms()
        return response.results.map { dto ->
            val id = extractIdFromUrl(dto.url)
            Film(
                id = id,
                title = dto.title,
                episodeNumber = dto.episodeId,
                releaseDate = dto.releaseDate
            )
        }
    }

    suspend fun getFilmDetail(id: Int): FilmDetail {
        val dto = api.getFilmDetail(id)

        val mainCharacters = dto.characters
            .take(5)
            .map { url ->
                apiPersona.getPersonByUrl(url).name
            }

        return FilmDetail(
            id = id,
            title = dto.title,
            episodeNumber = dto.episodeId,
            releaseDate = dto.releaseDate,
            openingCrawl = dto.openingCrawl,
            director = dto.director,
            producer = dto.producer,
            mainCharacters = mainCharacters
        )
    }
}