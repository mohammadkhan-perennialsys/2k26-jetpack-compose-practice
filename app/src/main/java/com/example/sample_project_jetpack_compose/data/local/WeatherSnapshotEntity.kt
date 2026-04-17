package com.example.sample_project_jetpack_compose.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather_snapshots")
data class WeatherSnapshotEntity(
    @PrimaryKey val id: Int = SINGLE_ROW_ID,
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
) {
    companion object {
        const val SINGLE_ROW_ID = 0
    }
}
