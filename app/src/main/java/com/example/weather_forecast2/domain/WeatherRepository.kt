package com.example.weather_forecast2.domain

import com.example.weather_forecast2.BuildConfig
import com.example.weather_forecast2.data.model.Weather
import com.example.weather_forecast2.data.remote.RetrofitInstance
import android.util.Log

class WeatherRepository {
    private val appId = BuildConfig.YAHOO_API_ID

    suspend fun getWeather(coordinates: String): Result<List<Weather>> {
        Log.d("WeatherRepository", "appId: $appId")
        return try {
            val response = RetrofitInstance.api.getWeather(
                coordinates = coordinates,
                appId = appId
            )
            val weatherList = response.feature[0].property.weatherList.weather
            Result.success(weatherList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}