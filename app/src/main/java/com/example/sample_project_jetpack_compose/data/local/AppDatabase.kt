package com.example.sample_project_jetpack_compose.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [WeatherSnapshotEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao
}
