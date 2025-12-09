package com.mvalencia.starwarsapp.data.model.ui

import com.mvalencia.starwarsapp.data.model.Starship
import com.mvalencia.starwarsapp.data.model.Vehicle

data class StarshipsVehiclesUiState(
    val isLoading: Boolean = false,
    val starships: List<Starship> = emptyList(),
    val vehicles: List<Vehicle> = emptyList(),
    val errorMessage: String? = null
)