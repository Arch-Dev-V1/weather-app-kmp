package com.example.kmpapp.domain.repository

import com.example.kmpapp.domain.model.Weather

interface  WeatherRepository {
    @Throws(Exception::class)
    suspend fun fetchWeather(latitude: Double, longitude: Double): Weather
}