package com.mvalencia.starwarsapp.data.model.ui

import com.mvalencia.starwarsapp.data.model.detail.PersonDetail

data class PersonDetailUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val person: PersonDetail? = null
)