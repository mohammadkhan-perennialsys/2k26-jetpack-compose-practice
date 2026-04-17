package com.example.sample_project_jetpack_compose.domain.repository

import com.example.sample_project_jetpack_compose.domain.model.WeatherSnapshot
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    fun observeSnapshot(): Flow<WeatherSnapshot?>

    suspend fun refresh(): Result<Unit>
}
