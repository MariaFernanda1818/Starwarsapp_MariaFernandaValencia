package com.mvalencia.starwarsapp.data.model.ui

import com.mvalencia.starwarsapp.data.model.Film

data class FilmsUiState(
    val isLoading: Boolean = false,
    val films: List<Film> = emptyList(),
    val errorMessage: String? = null
)