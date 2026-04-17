package com.example.sample_project_jetpack_compose.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

internal val Context.userPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "user_preferences",
)

object UserPreferenceKeys {
    val useCelsius = booleanPreferencesKey("use_celsius")
    val cityLabel = stringPreferencesKey("city_label")
}
