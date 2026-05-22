package com.example.weathercoursework.presentation

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.weathercoursework.R
import com.example.weathercoursework.domain.model.CityWeatherInfo

class CityWeatherViewHolder(
    itemView: View
) : RecyclerView.ViewHolder(itemView) {

    private val cityTextView: TextView =
        itemView.findViewById(R.id.cityTextView)

    private val temperatureTextView: TextView =
        itemView.findViewById(R.id.temperatureTextView)

    private val timeTextView: TextView =
        itemView.findViewById(R.id.timeTextView)

    fun bind(weatherInfo: CityWeatherInfo) {

        cityTextView.text = weatherInfo.city

        temperatureTextView.text = itemView.context.getString(
            R.string.temperature_format,
            weatherInfo.temperature
        )

        timeTextView.text = itemView.context.getString(
            R.string.time_format,
            weatherInfo.time
        )
    }
}