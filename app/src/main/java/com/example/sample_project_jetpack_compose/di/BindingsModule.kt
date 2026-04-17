package com.example.sample_project_jetpack_compose.di

import com.example.sample_project_jetpack_compose.data.preferences.UserPreferences
import com.example.sample_project_jetpack_compose.data.preferences.UserPreferencesDataStore
import com.example.sample_project_jetpack_compose.data.repository.WeatherRepositoryImpl
import com.example.sample_project_jetpack_compose.domain.repository.WeatherRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class BindingsModule {

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository

    @Binds
    @Singleton
    abstract fun bindUserPreferences(impl: UserPreferencesDataStore): UserPreferences
}
