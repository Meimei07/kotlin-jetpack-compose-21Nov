package com.example.a21nov_kotlin_jetpackcompose.ui.planetListScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class PlanetListViewModel: ViewModel() {
    // 1. create sealed interface with data classes
    sealed interface UiEvent {
        data class NavigateToDetail(val name: String): UiEvent
    }

    // for updating UI
    private val _uiState = MutableStateFlow(PlanetModel.getPlanets())
    val uiState: StateFlow<List<PlanetModel>> = _uiState.asStateFlow()

    // for triggering event
    // send action from view model to UI
    // 2. create Channel object
    private val _event = Channel<UiEvent>()
    val event = _event.receiveAsFlow()

    // 3. create function to handle a data class in the interface
    fun onPlanetClick(name: String) {
        viewModelScope.launch {
            _event.send(UiEvent.NavigateToDetail(name))
        }
    }
}