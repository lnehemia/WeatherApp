package com.example.weatherapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.container.RetrofitContainer
import com.example.weatherapp.ui.model.Weather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
sealed class WeatherUiState {
    object Empty : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(val weather: Weather) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {

    private val repository = RetrofitContainer.weatherRepository

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Empty)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun fetchWeather(city: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading
            try {
                val result = repository.getWeather(city)
                if (result != null) {
                    _uiState.value = WeatherUiState.Success(result)
                } else {
                    _uiState.value = WeatherUiState.Error("HTTP 404 Not Found")
                }
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error(e.message ?: "HTTP 404 Not Found")
            }
        }
    }
}
