package com.example.a21nov_kotlin_jetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.a21nov_kotlin_jetpackcompose.ui.planetDetail.PlanetDetailScreen
import com.example.a21nov_kotlin_jetpackcompose.ui.planetListScreen.PlanetListScreen
import com.example.a21nov_kotlin_jetpackcompose.ui.screens.login.LoginScreen

@Composable
fun MainApp(navController: NavHostController, modifier: Modifier) {
    // update to use nested navigation
    NavHost(
        navController = navController,
        startDestination = "auth",
        modifier = modifier,
    ) {
        // auth module
        navigation(
            startDestination = "login",
            route = "auth",
        ) {
            composable(route = "login") { LoginScreen(navController) }
            // screen register, forgot-password, etc
        }

        // home module
        navigation(
            startDestination = "planet-list",
            route = "home",
        ) {
            composable(route = "planet-list") { PlanetListScreen(navController) }
            composable(
                route = "planet-detail/{name}",
                arguments = listOf(navArgument("name") { NavType.StringType }),
            ) { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name") ?: "Unknown"
                PlanetDetailScreen(name)
            }
        }
    }
}