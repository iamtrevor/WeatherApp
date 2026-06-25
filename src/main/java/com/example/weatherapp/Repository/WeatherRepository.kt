package com.example.weatherapp.Repository

import com.example.weatherapp.Model.WeatherInfo


//interface that provides weather data
interface WeatherRepository {

    fun getWeatherForLocation(location : String) : WeatherInfo
    fun getAllLocations() : List<String>

}