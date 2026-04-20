package com.example.a216584_drnelson_lab04

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TransitViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TransitUiState())
    val uiState: StateFlow<TransitUiState> = _uiState.asStateFlow()

    fun updateDestination(dest: String) {
        _uiState.update { it.copy(destination = dest) }
    }

    fun selectRoute(terminal: String, time: String, dist: String) {
        _uiState.update { it.copy(
            selectedTerminal = terminal,
            estimatedTime = time,
            estimatedDistance = dist
        ) }
    }
}