package com.example.sample_project_jetpack_compose.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    @Query("SELECT * FROM weather_snapshots WHERE id = :id LIMIT 1")
    fun observeSnapshot(id: Int = WeatherSnapshotEntity.SINGLE_ROW_ID): Flow<WeatherSnapshotEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: WeatherSnapshotEntity)
}
