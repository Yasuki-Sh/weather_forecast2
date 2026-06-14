package com.example.weather_forecast2.data.remote

import com.example.weather_forecast2.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("weather/V1/place")
    suspend fun getWeather(
        @Query("coordinates") coordinates: String,
        @Query("output") output: String = "JSON",
        @Query("appid") appId: String,
    ): WeatherResponse
}