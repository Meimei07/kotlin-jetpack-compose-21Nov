package com.example.a21nov_kotlin_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a21nov_kotlin_jetpackcompose.ui.planetDetail.PlanetDetailScreen
import com.example.a21nov_kotlin_jetpackcompose.ui.planetListScreen.PlanetListScreen
import com.example.a21nov_kotlin_jetpackcompose.ui.screens.login.LoginScreen
import com.example.a21nov_kotlin_jetpackcompose.ui.theme.Purple40
import com.example.a21nov_kotlin_jetpackcompose.ui.theme._21Nov_Kotlin_JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            val currentBackStackEntry by navController.currentBackStackEntryAsState()
            val canNavigateBack = currentBackStackEntry != null && navController.previousBackStackEntry != null

            val currentRoute = currentBackStackEntry?.destination?.route
            val appBarTitle = when(currentRoute) {
                "login" -> "Login"
                "planet-list" -> "Planet List"
                else -> "Demo App"
            }

            _21Nov_Kotlin_JetpackComposeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .statusBarsPadding()
                                .background(
                                    Purple40
                                ),
                        ) {
                            if (canNavigateBack) {
                                Text(
                                    text = "Back",
                                    color = Color.White,
                                    modifier = Modifier
                                        .align(Alignment.CenterStart)
                                        .padding(start = 16.dp)
                                        .clickable {
                                            navController.popBackStack()
                                        },
                                )
                            }

                            Text(
                                text = appBarTitle,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .padding(vertical = 12.dp),
                            )
                        }
                    }
                ) { innerPadding ->
                    MainApp(navController, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainApp(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = "planet-list",
        modifier = modifier,
    ) {
        composable(route = "login") { LoginScreen(navController) }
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