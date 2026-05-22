package com.example.weatherapp.di

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val BASE_URL_WEATHER = "https://api.open-meteo.com/"
private const val BASE_URL_CITY = "https://api.api-ninjas.com/"
private const val API_NINJAS_KEY = "ТВОЙ_КЛЮЧ"

object NetworkModule {

    private val cityClient = OkHttpClient.Builder()
        .addInterceptor(
            Interceptor { chain ->
                val request = chain.request()
                    .newBuilder()
                    .addHeader("X-Api-Key", API_NINJAS_KEY)
                    .build()

                chain.proceed(request)
            }
        )
        .build()

    val weatherRetrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL_WEATHER)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val cityRetrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL_CITY)
        .client(cityClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}