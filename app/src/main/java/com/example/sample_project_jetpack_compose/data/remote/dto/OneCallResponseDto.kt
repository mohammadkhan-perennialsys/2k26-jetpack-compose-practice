package com.example.sample_project_jetpack_compose.data.remote.dto

import com.google.gson.annotations.SerializedName

data class OneCallResponseDto(
    val lat: Double,
    val lon: Double,
    val timezone: String,
    @SerializedName("timezone_offset") val timezoneOffset: Int,
    val current: CurrentDto,
    /** Gson leaves this null when the key is absent; the mapper treats null as empty. */
    val daily: List<DailyDto>?,
)

data class CurrentDto(
    val dt: Long,
    val temp: Double,
    val weather: List<WeatherInfoDto>,
)

data class DailyDto(
    val dt: Long,
    val summary: String?,
    val temp: DailyTempDto,
    val weather: List<WeatherInfoDto>,
)

data class DailyTempDto(
    val day: Double,
    val min: Double,
    val max: Double,
)

data class WeatherInfoDto(
    val id: Long,
    val main: String,
    val description: String,
    val icon: String,
)
