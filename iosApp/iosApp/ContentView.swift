import SwiftUI
import SharedLogic

struct ContentView: View {
    private let repository = WeatherRepository()
    @State private var weather: Weather?
    @State private var errorMessage: String?
    
    var body: some View {
        NavigationStack {
            Group {
                if let weather {
                    List {
                        Section("Current") {
                            Text("Temp: \(weather.current.temperature, specifier: "%.1f")°C")
                            Text("Feels like: \(weather.current.feelsLike, specifier: "%.1f")°C")
                            Text("Humidity: \(weather.current.humidity)%")
                        }
                        
                        Section("Daily Forecast") {
                            ForEach(weather.daily, id: \.id) { day in
                                HStack {
                                    Text(day.date)
                                    Spacer()
                                    Text("\(Int(day.minimumTemperature))° / \(Int(day.maximumTemperature))°")
                                }
                            }
                        }
                    }
                } else if let errorMessage {
                    Text(errorMessage).foregroundStyle(.red)
                } else {
                    ProgressView("Loading Weather...")
                }
            }
            .navigationTitle("Weather")
            .task {
                do {
                    weather = try await repository.fetchWeather(latitude: 30.6942, longitude: 76.8606)
                } catch {
                    errorMessage = error.localizedDescription
                }
            }
        }
    }
}
