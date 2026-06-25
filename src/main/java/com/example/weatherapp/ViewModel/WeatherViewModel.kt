package com.example.weatherapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.Repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel //tells hilt that this is a view model should be injectable
class WeatherViewModel @Inject constructor(
    private val weatherRepository: WeatherRepository
) : ViewModel() {


    //StateFlow is used to hold and expose the current state of your application or UI in a reactive way
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()


    private val _locations = MutableStateFlow<List<String>>(emptyList())
    val location : StateFlow<List<String>> = _locations.asStateFlow()

    private val _selectedLocation = MutableStateFlow<String>("")
    val selectedLocation : StateFlow<String> = _selectedLocation.asStateFlow()


    init {
        loadLocation()
    }


    private fun loadLocation(){
        viewModelScope.launch {
            val locationList = weatherRepository.getAllLocations()
            _locations.value = locationList

            if(locationList.isNotEmpty()){
                _selectedLocation.value = locationList[0]
                loadWeatherForLocation(locationList[0])
            }
        }
    }

    fun loadWeatherForLocation(location : String){
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading

            val weatherInfo = weatherRepository.getWeatherForLocation(location)
            _uiState.value = WeatherUiState.Success(weatherInfo)
        }
    }


    //called when the user selects a new location
    fun selectedLocation(location : String){
        _selectedLocation.value = location
        loadWeatherForLocation(location)
    }


}