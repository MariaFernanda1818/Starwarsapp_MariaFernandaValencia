package com.mvalencia.starwarsapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mvalencia.starwarsapp.data.model.ui.FilmDetailUiState
import com.mvalencia.starwarsapp.data.repository.FilmsRepository
import com.mvalencia.starwarsapp.utils.Constants.ERROR_LOADING_DETAIL
import kotlinx.coroutines.launch


class FilmDetailViewModel : ViewModel() {

    private val repository = FilmsRepository()

    var uiState by mutableStateOf(FilmDetailUiState())
        private set

    fun loadDetail(filmId: Int) {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val detail = repository.getFilmDetail(filmId)
                uiState = uiState.copy(
                    isLoading = false,
                    film = detail
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = ERROR_LOADING_DETAIL
                )
            }
        }
    }
}
