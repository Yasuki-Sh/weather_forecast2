package com.example.weather_forecast2.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weather_forecast2.domain.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun fetchWeather(coordinates: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading
            repository.getWeather(coordinates).fold(
                onSuccess = { weatherList ->
                    _uiState.value = WeatherUiState.Success(weatherList)
                },
                onFailure = { error ->
                    _uiState.value = WeatherUiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}