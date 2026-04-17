package com.example.sample_project_jetpack_compose.domain.model

data class WeatherSnapshot(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val currentTempKelvin: Double,
    val currentDescription: String,
    val currentIconCode: String,
    val dailyDateEpochSeconds: Long,
    val dailyMinKelvin: Double,
    val dailyMaxKelvin: Double,
    val dailyDescription: String,
    val updatedAtEpochMillis: Long,
)
