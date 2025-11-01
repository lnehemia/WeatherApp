package com.example.weatherapp.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherapp.R
import com.example.weatherapp.ui.viewmodel.WeatherUiState
import com.example.weatherapp.ui.viewmodel.WeatherViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun WeatherScreen(viewModel: WeatherViewModel) {
    var city by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.weather___home_2),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 60.dp, horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    placeholder = {
                        Text(
                            "Enter city name",
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1.2f)
                        .alpha(0.8f),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White.copy(alpha = 0.2f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.2f),
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.White.copy(alpha = 0.8f),
                        unfocusedPlaceholderColor = Color.White.copy(alpha = 0.8f)
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = { if (city.isNotBlank()) viewModel.fetchWeather(city) },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .height(56.dp)
                        .alpha(0.8f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.2f),
                        contentColor = Color.White
                    )
                ) {
                    Text("Search", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    when (val state = viewModel.uiState.collectAsState().value) {
                        is WeatherUiState.Empty -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Search,
                                        contentDescription = "Search icon",
                                        tint = Color.LightGray,
                                        modifier = Modifier.size(64.dp)
                                    )

                                    Spacer(modifier = Modifier.height(16.dp))

                                    Text(
                                        text = "Search for a city to get started",
                                        fontSize = 18.sp,
                                        color = Color.LightGray,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }


                        is WeatherUiState.Loading -> {
                            CircularProgressIndicator()
                        }

                        is WeatherUiState.Error -> {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Warning,
                                    contentDescription = null,
                                    tint = Color.Red,
                                    modifier = Modifier.size(48.dp)
                                )
                                Spacer(modifier = Modifier.height(20.dp))
                                Text(
                                    text = "Oops! Something went wrong",
                                    color = Color.White,
                                    fontSize = 20.sp
                                )
                                Spacer(modifier = Modifier.height(20.dp))
                                Text(
                                    text = state.message,
                                    fontSize = 20.sp,
                                    color = Color.White
                                )
                            }
                        }

                        is WeatherUiState.Success -> {
                            val weather = state.weather

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = "Location icon",
                                    tint = Color.White,
                                    modifier = Modifier.size(25.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = weather.city,
                                    fontSize = 25.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            val currentTime = remember {
                                SimpleDateFormat("MMMM d", Locale("id")).format(Date())
                            }
                            val updatedTime = remember {
                                SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
                            }

                            Text(
                                text = currentTime,
                                fontSize = 40.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = "Updated as of $updatedTime",
                                fontSize = 14.sp,
                                color = Color.White
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Row (
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ){
                                Column (
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ){
                                    AsyncImage(
                                        model = weather.iconUrl,
                                        contentDescription = "Weather icon",
                                        modifier = Modifier.size(100.dp)
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = weather.condition,
                                        fontSize = 25.sp,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "${weather.temperature}°C",
                                        fontSize = 48.sp,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                val pandaRes = when (weather.condition.lowercase()) {
                                    "rain" -> R.drawable.blue_and_black_bold_typography_quote_poster_2
                                    "clouds" -> R.drawable.blue_and_black_bold_typography_quote_poster
                                    else -> R.drawable.blue_and_black_bold_typography_quote_poster_3
                                }

                                Image(
                                    painter = painterResource(id = pandaRes),
                                    contentDescription = "Panda condition",
                                    modifier = Modifier.size(200.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(40.dp))

                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    WeatherInfoBox(
                                        painterResource(id = R.drawable.icon_humidity),
                                        "Humidity",
                                        "${weather.humidity}%"
                                    )
                                    WeatherInfoBox(
                                        painterResource(id = R.drawable.icon_wind),
                                        "Wind",
                                        "${weather.windSpeed} km/h"
                                    )
                                    WeatherInfoBox(
                                        painterResource(id = R.drawable.icon_feels_like),
                                        "Feels Like",
                                        "${weather.feelsLike}°"
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    WeatherInfoBox(
                                        painterResource(id = R.drawable.vector_2),
                                        "Rain Fall",
                                        "${weather.rainfall} mm"
                                    )
                                    WeatherInfoBox(
                                        painterResource(id = R.drawable.devices),
                                        "Pressure",
                                        "${weather.pressure} hPa"
                                    )
                                    WeatherInfoBox(
                                        painterResource(id = R.drawable.cloud),
                                        "Clouds",
                                        "${weather.clouds}%"
                                    )
                                }


                                Spacer(modifier = Modifier.height(30.dp))

                                val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.vector),
                                            contentDescription = "Sunrise",
                                            modifier = Modifier.size(28.dp),
                                            tint = Color.White
                                        )
                                        Text(
                                            text = "Sunrise",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.White
                                        )
                                        Text(
                                            text = sdf.format(Date(weather.sunrise * 1000)),
                                            fontSize = 16.sp,
                                            color = Color.White
                                        )
                                    }

                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.vector_21png),
                                            contentDescription = "Sunset",
                                            modifier = Modifier.size(28.dp),
                                            tint = Color.White
                                        )
                                        Text(
                                            text = "Sunset",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.White
                                        )
                                        Text(
                                            text = sdf.format(Date(weather.sunset * 1000)),
                                            fontSize = 16.sp,
                                            color = Color.White
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WeatherInfoBox(
    painter: Painter,
    label: String,
    value: String
) {
    Column(
        modifier = Modifier
            .width(100.dp)
            .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painter,
            contentDescription = label,
            tint = Color.White,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 12.sp, color = Color.White.copy(alpha = 0.8f))
        Text(value, fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}




