package com.example.weathercoursework.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.weathercoursework.R
import com.example.weathercoursework.domain.model.CityWeatherInfo

class CityWeatherAdapter : RecyclerView.Adapter<CityWeatherViewHolder>() {

    private val items = mutableListOf<CityWeatherInfo>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CityWeatherViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_city_weather, parent, false)

        return CityWeatherViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CityWeatherViewHolder,
        position: Int
    ) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newItems: List<CityWeatherInfo>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}