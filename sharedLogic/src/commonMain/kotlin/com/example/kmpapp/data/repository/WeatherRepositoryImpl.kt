package com.example.kmpapp.data.repository

import com.example.kmpapp.data.dto.WeatherResponseDTO
import com.example.kmpapp.data.mapper.WeatherMapper
import com.example.kmpapp.data.network.APIEndpoint
import com.example.kmpapp.data.network.KtorAPIClient
import com.example.kmpapp.domain.model.Weather
import com.example.kmpapp.domain.repository.WeatherRepository

class WeatherRepositoryImpl(
    private val apiClient: KtorAPIClient = KtorAPIClient()
): WeatherRepository {
    constructor(): this(KtorAPIClient())

    override suspend fun fetchWeather(
        latitude: Double,
        longitude: Double
    ): Weather {
        val dto: WeatherResponseDTO = apiClient.send(
            APIEndpoint.Forecast(latitude, longitude)
        )
        return WeatherMapper.map(dto)
    }
}