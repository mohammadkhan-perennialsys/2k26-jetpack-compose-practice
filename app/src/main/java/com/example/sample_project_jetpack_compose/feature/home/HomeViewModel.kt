package com.example.sample_project_jetpack_compose.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sample_project_jetpack_compose.data.preferences.UserPreferences
import com.example.sample_project_jetpack_compose.domain.model.WeatherSnapshot
import com.example.sample_project_jetpack_compose.domain.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val isRefreshing: Boolean = false,
    val errorMessage: String? = null,
    val weather: WeatherSnapshot? = null,
    val cityLabel: String = "",
    val useCelsius: Boolean = false,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val weatherRepository: WeatherRepository,
    private val userPreferences: UserPreferences,
) : ViewModel() {

    private val isRefreshing = MutableStateFlow(false)
    private val refreshError = MutableStateFlow<String?>(null)

    val uiState: StateFlow<HomeUiState> = combine(
        weatherRepository.observeSnapshot(),
        userPreferences.cityLabel,
        userPreferences.useCelsius,
        isRefreshing,
        refreshError,
    ) { snapshot, city, celsius, refreshing, error ->
        HomeUiState(
            isRefreshing = refreshing,
            errorMessage = error,
            weather = snapshot,
            cityLabel = city,
            useCelsius = celsius,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState(isRefreshing = true),
    )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            isRefreshing.update { true }
            refreshError.update { null }
            weatherRepository.refresh().onFailure { throwable ->
                refreshError.update { throwable.message ?: "Unable to refresh weather" }
            }
            isRefreshing.update { false }
        }
    }
}
