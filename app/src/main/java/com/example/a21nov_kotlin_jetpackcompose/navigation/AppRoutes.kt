package com.example.a21nov_kotlin_jetpackcompose.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoutes {
    @Serializable
    object AuthGraph

    @Serializable
    object MainGraph

    @Serializable
    object Login

    @Serializable
    object PlanetList

    @Serializable
    data class PlanetDetail(val name: String)
}