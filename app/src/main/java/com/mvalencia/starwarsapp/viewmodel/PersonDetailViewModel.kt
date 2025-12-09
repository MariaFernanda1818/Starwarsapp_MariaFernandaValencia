package com.mvalencia.starwarsapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.mvalencia.starwarsapp.data.model.ui.PersonDetailUiState
import com.mvalencia.starwarsapp.data.repository.PeopleRepository
import com.mvalencia.starwarsapp.utils.Constants.ERROR_NO_PUEDE_CARGAR
import com.mvalencia.starwarsapp.utils.Constants.PERSON_ID


class PersonDetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val repository = PeopleRepository()

    private val personId: Int = savedStateHandle[PERSON_ID] ?: -1

    var uiState by mutableStateOf(PersonDetailUiState(isLoading = true))
        private set

    init {
        loadDetail()
    }

    private fun loadDetail() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)
            try {
                val detail = repository.getPersonDetail(personId)
                uiState = uiState.copy(
                    isLoading = false,
                    person = detail
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    errorMessage = ERROR_NO_PUEDE_CARGAR
                )
            }
        }
    }
}
