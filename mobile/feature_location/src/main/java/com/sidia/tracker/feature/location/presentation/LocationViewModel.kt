package com.sidia.tracker.feature.location.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sidia.tracker.core.location.LocationSnapshot
import com.sidia.tracker.core.utils.Result
import com.sidia.tracker.feature.location.domain.GetLocationStreamUseCase
import com.sidia.tracker.feature.location.domain.SendLocationUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LocationUiState(
    val currentLocation: LocationSnapshot? = null,
    val tracking: Boolean = false,
    val lastSyncStatus: String = "Aguardando localização",
    val error: String? = null
)

class LocationViewModel(
    private val getLocationStreamUseCase: GetLocationStreamUseCase,
    private val sendLocationUseCase: SendLocationUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(LocationUiState())
    val uiState: StateFlow<LocationUiState> = _uiState.asStateFlow()

    fun startTracking() {
        if (_uiState.value.tracking) return

        viewModelScope.launch {
            _uiState.update { it.copy(tracking = true, error = null) }
            getLocationStreamUseCase().collect { location ->
                _uiState.update { it.copy(currentLocation = location) }
                when (val result = sendLocationUseCase(location)) {
                    is Result.Success -> _uiState.update { it.copy(lastSyncStatus = "Localização processada") }
                    is Result.Error -> _uiState.update {
                        it.copy(error = result.exception.message ?: "Falha ao sincronizar localização")
                    }
                    Result.Loading -> Unit
                }
            }
        }
    }
}
