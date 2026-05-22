package com.example.weathercoursework.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathercoursework.data.remote.NetworkModule
import com.example.weathercoursework.data.repository.WeatherRepository
import com.example.weathercoursework.domain.model.CityWeatherInfo
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository(
        weatherApiService = NetworkModule.weatherApiService
    )

    private val cities = listOf(
        Triple("Москва", 55.75, 37.61),
        Triple("Санкт-Петербург", 59.93, 30.31),
        Triple("Казань", 55.79, 49.12),
        Triple("Ижевск", 56.85, 53.23),
        Triple("Екатеринбург", 56.84, 60.61),
        Triple("Новосибирск", 55.03, 82.92)
    )

    private val _weatherList = MutableLiveData<List<CityWeatherInfo>>()
    val weatherList: LiveData<List<CityWeatherInfo>> = _weatherList

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadWeather() {
        viewModelScope.launch {
            try {

                val result = cities.map { city ->

                    repository.getWeather(
                        cityName = city.first,
                        latitude = city.second,
                        longitude = city.third
                    )
                }

                _weatherList.value = result

            } catch (exception: Exception) {

                _error.value = exception.message
            }
        }
    }
}