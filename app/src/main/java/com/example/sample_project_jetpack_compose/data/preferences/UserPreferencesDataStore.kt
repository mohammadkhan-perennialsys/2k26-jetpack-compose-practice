package com.example.sample_project_jetpack_compose.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Singleton
class UserPreferencesDataStore @Inject constructor(
    @ApplicationContext private val context: Context,
) : UserPreferences {

    override val useCelsius: Flow<Boolean> = context.userPreferencesDataStore.data.map { prefs ->
        prefs[UserPreferenceKeys.useCelsius] ?: false
    }

    override val cityLabel: Flow<String> = context.userPreferencesDataStore.data.map { prefs ->
        prefs[UserPreferenceKeys.cityLabel] ?: DEFAULT_CITY_LABEL
    }

    override suspend fun setUseCelsius(value: Boolean) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs[UserPreferenceKeys.useCelsius] = value
        }
    }

    override suspend fun setCityLabel(value: String) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs[UserPreferenceKeys.cityLabel] = value.trim().ifBlank { DEFAULT_CITY_LABEL }
        }
    }

    companion object {
        const val DEFAULT_CITY_LABEL = "Demo city"
    }
}
