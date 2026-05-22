package com.example.weathercoursework.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {

    private const val OPEN_METEO_BASE_URL = "https://api.open-meteo.com/v1/"

    val weatherApiService: WeatherApiService = Retrofit.Builder()
        .baseUrl(OPEN_METEO_BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherApiService::class.java)
}