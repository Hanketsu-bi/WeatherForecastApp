package com.example.weathercoursework.data.model

data class WeatherDto(
    val latitude: Double,
    val longitude: Double,
    val hourly: HourlyDto
)

data class HourlyDto(
    val time: List<String>,
    val temperature_2m: List<Double>
)