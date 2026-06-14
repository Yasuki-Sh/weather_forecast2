package com.example.weather_forecast2.ui

import com.example.weather_forecast2.data.model.Weather

sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val weatherList: List<Weather>) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}