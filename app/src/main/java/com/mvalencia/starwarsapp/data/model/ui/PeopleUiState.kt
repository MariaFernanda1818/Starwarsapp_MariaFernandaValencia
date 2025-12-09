package com.mvalencia.starwarsapp.data.model.ui

import com.mvalencia.starwarsapp.data.model.Person

data class PeopleUiState(
    val isLoading: Boolean = false,
    val people: List<Person> = emptyList(),
    val filteredPeople: List<Person> = emptyList(),
    val searchQuery: String = "",
    val errorMessage: String? = null
)