package com.example.a21nov_kotlin_jetpackcompose.ui.planetListScreen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlanetListViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(PlanetModel.getPlanets())

    val uiState: StateFlow<List<PlanetModel>> = _uiState.asStateFlow()
}