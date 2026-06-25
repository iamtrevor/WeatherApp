package com.example.weatherapp.DI

import android.app.Application
import dagger.hilt.android.HiltAndroidApp



//@HiltAndroidApp
//1-Triggers hilt code generation at compile time
//2-Creates a DI container at the app level
//3-Makes hilt aware of your apps lifecycle

@HiltAndroidApp
class WeatherApplication : Application()