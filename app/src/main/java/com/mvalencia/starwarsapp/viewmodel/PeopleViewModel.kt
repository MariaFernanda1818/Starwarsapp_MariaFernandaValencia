package com.mvalencia.starwarsapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mvalencia.starwarsapp.data.repository.PeopleRepository
import com.mvalencia.starwarsapp.data.model.ui.PeopleUiState
import com.mvalencia.starwarsapp.utils.Constants.ERROR_CARGAR_PERSONAJE
import kotlinx.coroutines.launch


class PeopleViewModel(
    private val repository: PeopleRepository = PeopleRepository()
) : ViewModel() {

    var uiState by mutableStateOf(PeopleUiState())
        private set

    init {
        loadPeople()
    }

    fun loadPeople() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val people = repository.getPeople()
                uiState = uiState.copy(
                    isLoading = false,
                    people = people,
                    filteredPeople = people
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = ERROR_CARGAR_PERSONAJE
                )
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        val filtered = if (query.isBlank()) {
            uiState.people
        } else {
            uiState.people.filter {
                it.name.contains(query, ignoreCase = true)
            }
        }

        uiState = uiState.copy(
            searchQuery = query,
            filteredPeople = filtered
        )
    }
}