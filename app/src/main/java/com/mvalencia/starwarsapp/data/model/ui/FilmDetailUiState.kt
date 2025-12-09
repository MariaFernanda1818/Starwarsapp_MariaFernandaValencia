package com.mvalencia.starwarsapp.data.model.ui

import com.mvalencia.starwarsapp.data.model.detail.FilmDetail

data class FilmDetailUiState(
    val isLoading: Boolean = false,
    val film: FilmDetail? = null,
    val errorMessage: String? = null
)