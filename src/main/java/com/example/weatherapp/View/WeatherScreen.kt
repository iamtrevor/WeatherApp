package com.example.weatherapp.View

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.weatherapp.ViewModel.WeatherUiState
import com.example.weatherapp.ViewModel.WeatherViewModel


//hiltViewModel allows us to
//inject a viewModel into a composable
//without the need for a viewModelProvider
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel = hiltViewModel()){

    //collect StateFlow values as Compose state
    val uiState by viewModel.uiState.collectAsState()
    val locations by viewModel.location.collectAsState()
    val selectedLocation by viewModel.selectedLocation.collectAsState()


    Scaffold(
        topBar = { TopAppBar(title = { Text(text = "Weather App") })}
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
            horizontalAlignment = Alignment.End)
        {

            LocationSelector(
                locations = locations,
                selectedLocation = selectedLocation,
                onLocationSelected = {location -> viewModel.selectedLocation(location)}
            )

            Spacer(modifier = Modifier.height(32.dp))


            //weather display based on ui state
            when(val state = uiState){
                is WeatherUiState.Loading -> {
                    CircularProgressIndicator()
                }
                is WeatherUiState.Success -> {
                    WeatherInfoDisplay(state.weatherInfo)
                }
                is WeatherUiState.Error -> {
                    Text(text = state.message, color = Color.Red)
                }
            }



        }
    }

}