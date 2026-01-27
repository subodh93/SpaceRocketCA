package com.thesubodhgupta.spacerocketca.presentation.rocketdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thesubodhgupta.spacerocketca.domain.model.Rocket
import com.thesubodhgupta.spacerocketca.domain.usecase.GetRocketDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RocketDetailUiState(
    val isLoading: Boolean = true,
    val rocket: Rocket? = null,
    val error: String? = null
)

@HiltViewModel
class RocketDetailViewModel @Inject constructor(
    private val getRocketDetailUseCase: GetRocketDetailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RocketDetailUiState())
    val uiState: StateFlow<RocketDetailUiState> = _uiState.asStateFlow()

    fun load(rocketId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            getRocketDetailUseCase(rocketId).collect { rocket ->
                _uiState.update {
                    it.copy(
                        rocket = rocket,
                        isLoading = false,
                        error = if (rocket == null) "Rocket not found" else null
                    )
                }
            }
        }
    }
}

