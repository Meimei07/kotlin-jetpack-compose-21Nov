package com.example.a21nov_kotlin_jetpackcompose.ui.planetListScreen

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.a21nov_kotlin_jetpackcompose.R

@Composable
fun PlanetListScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: PlanetListViewModel = viewModel()
) {
    val planets by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.event.collect { event ->
            when(event) {
                is PlanetListViewModel.UiEvent.NavigateToDetail -> {
                    navController.navigate("planet-detail/${event.name}")
                }
            }
        }
    }

    LazyColumn(modifier) {
        stickyHeader {
            Text(
                text = "Planet List",
                modifier = Modifier.fillMaxWidth().background(Color.White)
            )
        }

        items(planets, key = { it.name }) {
            PlanetItemView(it) {
                viewModel.onPlanetClick(it.name)
            }
        }
    }
}

@Composable
fun PlanetItemView(planet: PlanetModel, handleItemClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 15.dp)
            .clickable { handleItemClick() },
    ) {
        Image(
            painter = painterResource(planet.imgRes),
            contentDescription = planet.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(100.dp),
        )

        Column(
            modifier = Modifier.padding(start = 8.dp),
        ) {
            Text(
                text = planet.name,
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "${planet.moonCount} ${if(planet.moonCount > 1) "moon" else "moons"}",
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PlanetItemPreview() {
    MaterialTheme() {
        PlanetListScreen(rememberNavController())
    }
}