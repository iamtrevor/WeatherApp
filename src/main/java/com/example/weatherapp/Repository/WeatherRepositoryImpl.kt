package com.example.weatherapp.Repository

import com.example.weatherapp.Model.WeatherInfo
import javax.inject.Inject



class WeatherRepositoryImpl @Inject constructor() : WeatherRepository  {

    private val weatherData = mapOf(
        "New York" to WeatherInfo("New York", 25, "Sunny"),
        "London" to WeatherInfo("London", 20, "Cloudy"),
        "Tokyo" to WeatherInfo("Tokyo", 28, "Rainy"),
        "Paris" to WeatherInfo("Paris", 22, "Partly Cloudy"),
        "Sydney" to WeatherInfo("Sydney", 27, "Sunny"),
        "Rio de Janeiro" to WeatherInfo("Rio de Janeiro", 24, "Sunny"),
        "Dubai" to WeatherInfo("Dubai", 30, "Sunny"),
    )

    override fun getWeatherForLocation(location: String): WeatherInfo {
        //return weather data for the given location
        return weatherData[location] ?: WeatherInfo(location, 0, "Unknown")
    }

    override fun getAllLocations(): List<String> {
        return weatherData.keys.toList()
    }


}