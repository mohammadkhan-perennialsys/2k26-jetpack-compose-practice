package com.example.sample_project_jetpack_compose.di

import android.content.Context
import androidx.room.Room
import com.example.sample_project_jetpack_compose.data.local.AppDatabase
import com.example.sample_project_jetpack_compose.data.local.WeatherDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "weather_demo.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideWeatherDao(database: AppDatabase): WeatherDao = database.weatherDao()
}
