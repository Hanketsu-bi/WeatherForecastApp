package com.example.weathercoursework.presentation

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.weathercoursework.R

class MainActivity : AppCompatActivity() {

    private val viewModel: WeatherViewModel by viewModels()
    private val adapter = CityWeatherAdapter()

    private lateinit var weatherRecyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        weatherRecyclerView = findViewById(R.id.weatherRecyclerView)

        weatherRecyclerView.layoutManager = LinearLayoutManager(this)
        weatherRecyclerView.adapter = adapter

        viewModel.weatherList.observe(this) { weatherList ->
            adapter.submitList(weatherList)
        }

        viewModel.error.observe(this) { error ->
            Toast.makeText(this, error ?: getString(R.string.loading_error), Toast.LENGTH_LONG).show()
        }

        viewModel.loadWeather()
    }
}