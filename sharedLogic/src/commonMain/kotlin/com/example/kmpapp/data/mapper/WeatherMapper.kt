package com.example.kmpapp.data.mapper

import com.example.kmpapp.domain.model.CurrentWeather
import com.example.kmpapp.domain.model.DailyForecast
import com.example.kmpapp.domain.model.HourlyForecast
import com.example.kmpapp.domain.model.Weather
import com.example.kmpapp.data.dto.WeatherResponseDTO

object WeatherMapper {
    fun map(dto: WeatherResponseDTO): Weather {
        val current = CurrentWeather(
            time = dto.current.time,
            temperature = dto.current.temperature2m,
            feelsLike = dto.current.apparentTemperature,
            humidity = dto.current.relativeHumidity2m,
            isDay = dto.current.isDay == 1,
            precipitation = dto.current.precipitation,
            weatherCode = dto.current.weatherCode,
            windSpeed = dto.current.windSpeed10m
        )
        val hourly = dto.hourly.time.indices.map { index ->
            HourlyForecast(
                id = dto.hourly.time[index],
                time = dto.hourly.time[index],
                temperature = dto.hourly.temperature2m[index],
                precipitationProbability = dto.hourly.precipitationProbability[index],
                weatherCode = dto.hourly.weatherCode[index]
            )
        }
        val daily = dto.daily.time.indices.map { index ->
            DailyForecast(
                id = dto.daily.time[index],
                date = dto.daily.time[index],
                minimumTemperature = dto.daily.temperature2mMin[index],
                maximumTemperature = dto.daily.temperature2mMax[index],
                weatherCode = dto.daily.weatherCode[index],
                sunrise = dto.daily.sunrise[index],
                sunset = dto.daily.sunset[index]
            )
        }

        return Weather(
            latitude = dto.latitude,
            longitude = dto.longitude,
            timezone = dto.timezone,
            current = current,
            hourly = hourly,
            daily = daily
        )
    }
}