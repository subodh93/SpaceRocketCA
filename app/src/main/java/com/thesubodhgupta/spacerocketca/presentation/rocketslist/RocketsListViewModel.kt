package com.thesubodhgupta.spacerocketca.presentation.rocketslist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thesubodhgupta.spacerocketca.domain.model.Rocket
import com.thesubodhgupta.spacerocketca.domain.repository.RocketRepository
import com.thesubodhgupta.spacerocketca.domain.usecase.GetRocketsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RocketsListUiState(
    val isLoading: Boolean = false,
    val rockets: List<Rocket> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class RocketsListViewModel @Inject constructor(
    private val getRocketsUseCase: GetRocketsUseCase,
    private val repository: RocketRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RocketsListUiState(isLoading = true))
    val uiState: StateFlow<RocketsListUiState> = _uiState.asStateFlow()

    init {
        observeRockets()
        refresh()
    }

    private fun observeRockets() {
        viewModelScope.launch {
            getRocketsUseCase().collect { rockets ->
                _uiState.update {
                    it.copy(
                        rockets = rockets,
                        isLoading = false,
                        error = if (rockets.isEmpty()) "No rockets available" else null
                    )
                }
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                repository.refreshRockets()
            } catch (e: Exception) {
                // In case repository ever propagates errors, stop loading and surface a message.
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Failed to refresh"
                    )
                }
                return@launch
            }

            // Always stop loading after a refresh finishes.
            // If there is no data (e.g., no internet and empty cache),
            // keep rockets empty and show a friendly message instead of a loader.
            _uiState.update { state ->
                state.copy(
                    isLoading = false,
                    error = if (state.rockets.isEmpty()) "No rockets available" else null
                )
            }
        }
    }
}

