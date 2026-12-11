package com.example.kmpapp.domain.model

data class Weather(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeather,
    val hourly: List<HourlyForecast>,
    val daily: List<DailyForecast>
)

data class CurrentWeather(
    val time: String,
    val temperature: Double,
    val feelsLike: Double,
    val humidity: Int,
    val isDay: Boolean,
    val precipitation: Double,
    val weatherCode: Int,
    val windSpeed: Double
)

data class HourlyForecast(
    val id: String,
    val time: String,
    val temperature: Double,
    val precipitationProbability: Int,
    val weatherCode: Int
)

data class DailyForecast(
    val id: String,
    val date: String,
    val minimumTemperature: Double,
    val maximumTemperature: Double,
    val weatherCode: Int,
    val sunrise: String,
    val sunset: String
)