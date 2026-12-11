//package http.weatherrepositoryimpl
//import com.example.kmpapp.data.network.APIEndpoint
//import com.example.kmpapp.data.network.KtorAPIClient
//import com.example.kmpapp.data.dto.WeatherResponseDTO
//import com.example.kmpapp.data.mapper.WeatherMapper
//import com.example.kmpapp.domain.model.Weather
//
//class WeatherRepository(
//    private val apiClient: KtorAPIClient
//) {
//    constructor() : this(
//        apiClient = KtorAPIClient()
//    )
//
//    @Throws(Exception::class)
//    suspend fun fetchWeather(latitude: Double, longitude: Double): Weather {
//        val dto: WeatherResponseDTO = apiClient.send(
//            APIEndpoint.Forecast(latitude = latitude, longitude = longitude)
//        )
//        return WeatherMapper.map(dto)
//    }
//}