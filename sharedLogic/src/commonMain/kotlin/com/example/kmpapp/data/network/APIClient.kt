package com.example.kmpapp.data.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import io.ktor.client.request.request
import io.ktor.client.request.url
import io.ktor.http.isSuccess
import io.ktor.serialization.JsonConvertException
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonNamingStrategy

sealed class NetworkError(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class HttpStatusCode(val code: Int) : NetworkError("HTTP error: $code")
    class DecodingFailed(cause: Throwable) : NetworkError("Failed to decode JSON", cause)
    class RequestFailed(cause: Throwable) : NetworkError("Network request failed", cause)
}

class KtorAPIClient(
    val client: HttpClient = defaultHttpClient()
) {
    suspend inline fun <reified Response> send(endpoint: APIEndpoint): Response {
        try {
            val response = client.request {
                method = endpoint.method
                url("${endpoint.baseUrl}${endpoint.path}")

                endpoint.headers.forEach { (key, value) ->
                    headers { append(key, value) }
                }

                endpoint.queryParameters.forEach { (key, value) ->
                    parameter(key, value)
                }
            }

            println("DEBUG:: = $response.body<Any?>().toString()")
            if (!response.status.isSuccess()) {
                throw NetworkError.HttpStatusCode(response.status.value)
            }

            return try {
                response.body<Response>()
            } catch (e: JsonConvertException) {
                println("WEATHER_DEBUG: Decode error detail -> ${e.message}")
                throw NetworkError.DecodingFailed(e)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: NetworkError) {
            throw e
        } catch (e: Exception) {
            throw NetworkError.RequestFailed(e)
        }
    }

    companion object {
        @OptIn(ExperimentalSerializationApi::class)
        fun defaultHttpClient(): HttpClient = HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    namingStrategy = JsonNamingStrategy.SnakeCase
                })
            }
        }
    }
}
