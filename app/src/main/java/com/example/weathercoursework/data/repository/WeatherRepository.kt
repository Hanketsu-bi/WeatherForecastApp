package com.example.weathercoursework.data.repository

import com.example.weathercoursework.data.remote.WeatherApiService
import com.example.weathercoursework.domain.model.CityWeatherInfo

class WeatherRepository(
    private val weatherApiService: WeatherApiService
) {

    suspend fun getWeather(
        cityName: String,
        latitude: Double,
        longitude: Double
    ): CityWeatherInfo {

        val weather = weatherApiService.getForecast(
            latitude = latitude,
            longitude = longitude
        )

        return CityWeatherInfo(
            city = cityName,
            temperature = weather.hourly.temperature_2m.first(),
            time = weather.hourly.time.first()
        )
    }
}