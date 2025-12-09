package com.mvalencia.starwarsapp.data.model.ui

import com.mvalencia.starwarsapp.data.model.Planet

data class PlanetsUiState(
    val isLoading: Boolean = false,
    val planets: List<Planet> = emptyList(),
    val errorMessage: String? = null
)