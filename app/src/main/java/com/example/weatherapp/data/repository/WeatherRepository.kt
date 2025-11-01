package com.example.weatherapp.data.repository

import com.example.weatherapp.data.service.WeatherService
import com.example.weatherapp.ui.model.Weather

class WeatherRepository(
    private val api: WeatherService,
    private val apiKey: String = "52883315a97c687e67a5bcc822eed637"
) {
    suspend fun getWeather(city: String): Weather? {
        val response = api.getWeather(city = city, apiKey = apiKey)
        if (response.isSuccessful && response.body() != null) {
            val data = response.body()!!
            return Weather(
                city = data.name,
                temperature = data.main.temp.toInt(),
                description = data.weather.firstOrNull()?.description ?: "",
                humidity = data.main.humidity,
                windSpeed = data.wind.speed.toInt(),
                feelsLike = data.main.feels_like.toInt(),
                rainfall = data.rain?.oneHour ?: 0.0,
                pressure = data.main.pressure,
                clouds = data.clouds.all,
                iconUrl = "https://openweathermap.org/img/wn/${data.weather.firstOrNull()?.icon}.png",
                condition = data.weather.firstOrNull()?.main ?: "",
                sunrise = data.sys.sunrise.toLong(),
                sunset = data.sys.sunset.toLong()
            )
        }
        return null
    }
}
