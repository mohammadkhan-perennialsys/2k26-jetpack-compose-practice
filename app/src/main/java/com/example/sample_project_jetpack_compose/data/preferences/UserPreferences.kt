package com.example.sample_project_jetpack_compose.data.preferences

import kotlinx.coroutines.flow.Flow

interface UserPreferences {
    val useCelsius: Flow<Boolean>
    val cityLabel: Flow<String>

    suspend fun setUseCelsius(value: Boolean)
    suspend fun setCityLabel(value: String)
}
