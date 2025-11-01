package com.example.weatherapp.data.dto
import com.google.gson.annotations.SerializedName

data class Rain(
    @SerializedName("1h") val oneHour: Double? = 0.0
)