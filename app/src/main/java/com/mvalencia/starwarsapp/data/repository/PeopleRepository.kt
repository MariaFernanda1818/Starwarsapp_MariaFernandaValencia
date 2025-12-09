package com.mvalencia.starwarsapp.data.repository

import com.mvalencia.starwarsapp.data.model.Person
import com.mvalencia.starwarsapp.data.model.detail.PersonDetail
import com.mvalencia.starwarsapp.data.remote.FilmsApi
import com.mvalencia.starwarsapp.data.remote.PeopleApi
import com.mvalencia.starwarsapp.data.remote.PlanetsApi
import com.mvalencia.starwarsapp.utils.RetrofitProvider
import com.mvalencia.starwarsapp.utils.RetrofitProvider.extractIdFromUrl

class PeopleRepository(
    private val api: PeopleApi = RetrofitProvider.createService(),
    private val planetApi: PlanetsApi = RetrofitProvider.createService(),
    private val filmApi: FilmsApi = RetrofitProvider.createService()

    ) {

    suspend fun getPeople(): List<Person> {
        val response = api.getPeople()
        return response.results.map { dto ->
            val id = extractIdFromUrl(dto.url)
            Person(
                id = id,
                name = dto.name
            )
        }
    }

    suspend fun getPersonDetail(id: Int): PersonDetail {
        val dto = api.getPersonDetail(id)

        val planet = planetApi.getPlanetByUrl(dto.homeworld)

        val filmTitles = dto.films.map { filmUrl ->
            filmApi.getFilmByUrl(filmUrl).title
        }

        return PersonDetail(
            id = id,
            name = dto.name,
            height = dto.height,
            mass = dto.mass,
            gender = dto.gender,
            homeworldName = planet.name,
            filmTitles = filmTitles
        )
    }
}
