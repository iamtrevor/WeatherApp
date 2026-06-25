package com.example.weatherapp.DI

import com.example.weatherapp.Repository.WeatherRepository
import com.example.weatherapp.Repository.WeatherRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


//Hilt module: used to tell Hilt how to provide
//dependencies that it can't figure out on it's own
@Module // a provider for dependencies
@InstallIn(SingletonComponent::class) //tells hilt how the module will be installed
abstract class RepositoryModule {

    @Binds //tells hilt which implementation to use for the interface
    @Singleton //ensures only one instance of the interface is created
    abstract fun bindWeatherRepository(weatherRepositoryImpl: WeatherRepositoryImpl) : WeatherRepository


}