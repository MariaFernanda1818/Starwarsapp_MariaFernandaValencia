package com.mvalencia.starwarsapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mvalencia.starwarsapp.data.model.ui.PlanetsUiState
import com.mvalencia.starwarsapp.data.repository.PlanetsRepository
import com.mvalencia.starwarsapp.utils.Constants.ERROR_CARGAR_PLANETAS
import kotlinx.coroutines.launch


class PlanetsViewModel(
    private val repository: PlanetsRepository = PlanetsRepository()
) : ViewModel() {

    var uiState by mutableStateOf(PlanetsUiState())
        private set

    init {
        loadPlanets()
    }

    fun loadPlanets() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val planets = repository.getPlanets()
                uiState = uiState.copy(isLoading = false, planets = planets)
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = ERROR_CARGAR_PLANETAS
                )
            }
        }
    }
}
