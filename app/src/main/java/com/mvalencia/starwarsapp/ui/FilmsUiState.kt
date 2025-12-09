package com.mvalencia.starwarsapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mvalencia.starwarsapp.data.model.ui.FilmsUiState
import com.mvalencia.starwarsapp.data.repository.FilmsRepository
import com.mvalencia.starwarsapp.utils.Constants.ERROR_CARGAR_PELICULA
import kotlinx.coroutines.launch

class FilmsViewModel(
    private val repository: FilmsRepository = FilmsRepository()
) : ViewModel() {

    var uiState by mutableStateOf(FilmsUiState())
        private set

    init {
        loadFilms()
    }

    fun loadFilms() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val films = repository.getFilms()
                uiState = uiState.copy(
                    isLoading = false,
                    films = films
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = ERROR_CARGAR_PELICULA
                )
            }
        }
    }
}
