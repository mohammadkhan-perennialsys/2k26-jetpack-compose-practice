package com.example.sample_project_jetpack_compose.data.mappers

import com.example.sample_project_jetpack_compose.data.local.WeatherSnapshotEntity
import com.example.sample_project_jetpack_compose.data.remote.dto.OneCallResponseDto
import com.example.sample_project_jetpack_compose.domain.model.WeatherSnapshot

fun OneCallResponseDto.toEntity(updatedAtEpochMillis: Long = System.currentTimeMillis()): WeatherSnapshotEntity {
    val firstDaily = (daily ?: emptyList()).firstOrNull()
        ?: error("Mock JSON must include at least one daily entry")
    val currentInfo = current.weather.firstOrNull() ?: error("Mock JSON must include current.weather")
    val dailyInfo = firstDaily.weather.firstOrNull() ?: error("Mock JSON must include daily.weather")

    return WeatherSnapshotEntity(
        latitude = lat,
        longitude = lon,
        timezone = timezone,
        currentTempKelvin = current.temp,
        currentDescription = currentInfo.description,
        currentIconCode = currentInfo.icon,
        dailyDateEpochSeconds = firstDaily.dt,
        dailyMinKelvin = firstDaily.temp.min,
        dailyMaxKelvin = firstDaily.temp.max,
        dailyDescription = firstDaily.summary ?: dailyInfo.description,
        updatedAtEpochMillis = updatedAtEpochMillis,
    )
}

fun WeatherSnapshotEntity.toDomain(): WeatherSnapshot = WeatherSnapshot(
    latitude = latitude,
    longitude = longitude,
    timezone = timezone,
    currentTempKelvin = currentTempKelvin,
    currentDescription = currentDescription,
    currentIconCode = currentIconCode,
    dailyDateEpochSeconds = dailyDateEpochSeconds,
    dailyMinKelvin = dailyMinKelvin,
    dailyMaxKelvin = dailyMaxKelvin,
    dailyDescription = dailyDescription,
    updatedAtEpochMillis = updatedAtEpochMillis,
)
