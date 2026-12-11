package com.example.kmpapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kmpapp.domain.model.Weather
import com.example.kmpapp.presentation.WeatherUiState
import com.example.kmpapp.presentation.WeatherViewModel

@Preview
@Composable
fun App(viewModel: WeatherViewModel = remember { WeatherViewModel() }) {
    val uiState by viewModel.uiState.collectAsState()

    MaterialTheme {
        // 1. Keep a single instance across recompositions
        Surface(modifier = Modifier.fillMaxSize()) {
            when(val state = uiState) {
                is WeatherUiState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                is WeatherUiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = state.message, color = MaterialTheme.colorScheme.error)
                    }
                }
                is WeatherUiState.Success -> {
                    WeatherContent(state.weather)
                }

            }
        }
    }
}
@Composable
fun WeatherContent(
    weather: Weather
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Current: ${weather.current.temperature}°C",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Feels like: ${weather.current.feelsLike}°C • Humidity: ${weather.current.humidity}%",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        items(weather.daily, key = { it.id }) { day ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = day.date)
                    Text(text = "${day.minimumTemperature.toInt()}° / ${day.maximumTemperature.toInt()}°")
                }
            }
        }
    }
}