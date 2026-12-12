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
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.a21nov_kotlin_jetpackcompose.navigation.MainApp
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

            _21Nov_Kotlin_JetpackComposeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        MyAppBar(navController)
                    }
                ) { innerPadding ->
                    MainApp(navController, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppBar(navController: NavHostController) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val canNavigateBack = currentBackStackEntry != null && navController.previousBackStackEntry != null

    val currentRoute = currentBackStackEntry?.destination?.route
    val parentRoute = currentBackStackEntry?.destination?.parent?.route

    val appBarTitle = when(currentRoute) {
        "planet-list" -> "Planet List"
        else -> "Demo App"
    }

    if(parentRoute == "auth") return

    CenterAlignedTopAppBar(
        modifier = Modifier.statusBarsPadding(),

        title = {
            Text(
                text = appBarTitle,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(vertical = 12.dp),
            )
        },

        navigationIcon = {
            if (canNavigateBack) {
                Text(
                    text = "Back",
                    color = Color.White,
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .clickable {
                            navController.popBackStack()
                        },
                )
            }
        },

        actions = {
            if(currentRoute == "planet-list") {
                TextButton(onClick = {
                    navController.navigate("auth") {
                        popUpTo("home") { inclusive = true }
                    }
                }) {
                    Text("Logout", fontSize = 18.sp, color = Color.White)
                }
            }
        },

        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Purple40,
        ),
    )
}