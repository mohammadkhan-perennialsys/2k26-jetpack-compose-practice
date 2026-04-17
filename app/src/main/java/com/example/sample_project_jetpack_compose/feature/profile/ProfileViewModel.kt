package com.example.sample_project_jetpack_compose.feature.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sample_project_jetpack_compose.data.preferences.UserPreferences
import com.example.sample_project_jetpack_compose.domain.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ProfileUiState(
    val cityLabel: String = "",
    val useCelsius: Boolean = false,
    val weatherIconCode: String? = null,
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userPreferences: UserPreferences,
    private val weatherRepository: WeatherRepository,
) : ViewModel() {

    val uiState: StateFlow<ProfileUiState> = combine(
        userPreferences.cityLabel,
        userPreferences.useCelsius,
        weatherRepository.observeSnapshot(),
    ) { city, celsius, snapshot ->
        ProfileUiState(
            cityLabel = city,
            useCelsius = celsius,
            weatherIconCode = snapshot?.currentIconCode,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProfileUiState(),
    )

    fun setUseCelsius(enabled: Boolean) {
        viewModelScope.launch {
            userPreferences.setUseCelsius(enabled)
        }
    }

    fun saveCityLabel(label: String) {
        viewModelScope.launch {
            userPreferences.setCityLabel(label)
        }
    }
}
