package com.example.weatherapp.ViewModel

import com.example.weatherapp.Model.WeatherInfo

//defines a fixed set of subclasses
sealed class WeatherUiState {
    data class Success(val weatherInfo: WeatherInfo) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
    data object Loading : WeatherUiState()
}