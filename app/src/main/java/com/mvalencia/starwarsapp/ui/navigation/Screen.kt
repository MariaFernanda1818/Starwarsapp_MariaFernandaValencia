package com.mvalencia.starwarsapp.ui.navigation

import com.mvalencia.starwarsapp.utils.Constants

sealed class Screen(val route: String) {

    data object Home : Screen(Constants.HOME)

    data object PeopleList : Screen(Constants.PEOPLE_LIST)

    data object PersonDetail :
        Screen("${Constants.PERSON_DETAIL_NAV}/{${Constants.PERSON_DETAIL_ARG}}") {

        fun createRoute(personId: Int) =
            "${Constants.PERSON_DETAIL_NAV}/$personId"
    }

    data object FilmsList : Screen(Constants.FILMS_LIST)

    data object FilmDetail :
        Screen("${Constants.FILM_DETAIL_NAV}/{${Constants.FILM_DETAIL_ARG}}") {

        fun createRoute(filmId: Int) =
            "${Constants.FILM_DETAIL_NAV}/$filmId"
    }

    data object PlanetsList : Screen(Constants.PLANETS_LIST)

    data object StarshipsVehiclesList :
        Screen(Constants.STARSHIPS_VEHICLES_LIST)
}
