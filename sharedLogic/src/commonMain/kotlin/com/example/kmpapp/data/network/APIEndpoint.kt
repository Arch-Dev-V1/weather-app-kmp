package com.example.kmpapp.data.network
import io.ktor.http.HttpMethod

sealed interface APIEndpoint {
    val baseUrl: String
    val path: String
    val method: HttpMethod
    val queryParameters: Map<String, String>
    val headers: Map<String, String>
        get() = emptyMap()

    data class Forecast(
        val latitude: Double,
        val longitude: Double
    ): APIEndpoint {
        override val baseUrl = "https://api.open-meteo.com"
        override val path = "/v1/forecast"
        override val method = HttpMethod.Get
        override val queryParameters: Map<String, String>
            get() = mapOf(
                "latitude" to latitude.toString(),
                "longitude" to longitude.toString(),
                "current" to "temperature_2m,relative_humidity_2m,apparent_temperature,is_day,precipitation,weather_code,wind_speed_10m",
                "hourly" to "temperature_2m,precipitation_probability,weather_code",
                "daily" to "weather_code,temperature_2m_max,temperature_2m_min,sunrise,sunset",
                "timezone" to "auto"
            )
    }
    data class SearchCity(
        val query: String,
        val count: Int = 10
    ) : APIEndpoint {
        override val baseUrl = "https://open-meteo.com"
        override val path = "/v1/search"
        override val method = HttpMethod.Get
        override val queryParameters = mapOf(
            "name" to query,
            "count" to count.toString(),
            "language" to "en",
            "format" to "json"
        )
    }
}