package com.mvalencia.starwarsapp.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mvalencia.starwarsapp.data.model.ui.StarshipsVehiclesUiState
import com.mvalencia.starwarsapp.data.repository.StarshipsRepository
import com.mvalencia.starwarsapp.data.repository.VehiclesRepository
import com.mvalencia.starwarsapp.utils.Constants.ERROR_CARGAR_NAVES_PERSONAJES
import kotlinx.coroutines.launch

class StarshipsVehiclesViewModel(
    private val repository: StarshipsRepository = StarshipsRepository(),
    private val repositoryVeh: VehiclesRepository = VehiclesRepository()
) : ViewModel() {

    var uiState by mutableStateOf(StarshipsVehiclesUiState())
        private set

    init {
        loadData()
    }

    fun reload() {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val starships = repository.getStarships()
                val vehicles = repositoryVeh.getVehicles()
                uiState = uiState.copy(
                    isLoading = false,
                    starships = starships,
                    vehicles = vehicles
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = ERROR_CARGAR_NAVES_PERSONAJES
                )
            }
        }
    }
}
