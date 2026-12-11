package com.example.kmpapp.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponseDTO(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeatherDTO,
    val hourly: HourlyWeatherDTO,
    val daily: DailyWeatherDTO
)

@Serializable
data class CurrentWeatherDTO(
    val time: String,
    @SerialName("temperature_2m") val temperature2m: Double,
    @SerialName("relative_humidity_2m") val relativeHumidity2m: Int,
    val apparentTemperature: Double,
    val isDay: Int,
    val precipitation: Double,
    val weatherCode: Int,
    @SerialName("wind_speed_10m") val windSpeed10m: Double
)

@Serializable
data class HourlyWeatherDTO(
    val time: List<String>,
    @SerialName("temperature_2m") val temperature2m: List<Double>,
    val precipitationProbability: List<Int>,
    val weatherCode: List<Int>
)

@Serializable
data class DailyWeatherDTO(
    val time: List<String>,
    val weatherCode: List<Int>,
    @SerialName("temperature_2m_max") val temperature2mMax: List<Double>,
    @SerialName("temperature_2m_min") val temperature2mMin: List<Double>,
    val sunrise: List<String>,
    val sunset: List<String>
)