package com.example.kmpapp.domain.usecase

import com.example.kmpapp.data.repository.WeatherRepositoryImpl
import com.example.kmpapp.domain.model.Weather
import com.example.kmpapp.domain.repository.WeatherRepository

class GetWeatherUseCase(private val repository: WeatherRepository) {
    constructor(): this(WeatherRepositoryImpl())

    @Throws(Exception::class)
    suspend operator fun invoke(latitude: Double, longitude: Double): Weather {
        return repository.fetchWeather(latitude, longitude)
    }
}