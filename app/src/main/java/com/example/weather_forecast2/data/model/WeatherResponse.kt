package com.example.weather_forecast2.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("ResultInfo") val resultInfo: ResultInfo,
    @SerializedName("Feature") val feature: List<Feature>
)

data class ResultInfo(
    @SerializedName("Status") val status: Int,
)

data class Feature(
    @SerializedName("Property") val property: Property
)

data class Property(
    @SerializedName("WeatherList") val weatherList: WeatherList
)

data class WeatherList(
    @SerializedName("Weather") val weather: List<Weather>
)

data class Weather(
    @SerializedName("Type") val type: String,
    @SerializedName("Date") val date: String,
    @SerializedName("Rainfall") val rainfall: Double
)