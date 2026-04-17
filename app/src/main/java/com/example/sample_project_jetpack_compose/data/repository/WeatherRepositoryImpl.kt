package com.example.sample_project_jetpack_compose.data.repository

import com.example.sample_project_jetpack_compose.data.local.WeatherDao
import com.example.sample_project_jetpack_compose.data.mappers.toDomain
import com.example.sample_project_jetpack_compose.data.mappers.toEntity
import com.example.sample_project_jetpack_compose.data.remote.WeatherApi
import com.example.sample_project_jetpack_compose.domain.model.WeatherSnapshot
import com.example.sample_project_jetpack_compose.domain.repository.WeatherRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

@Singleton
class WeatherRepositoryImpl @Inject constructor(
    private val weatherApi: WeatherApi,
    private val weatherDao: WeatherDao,
) : WeatherRepository {

    override fun observeSnapshot(): Flow<WeatherSnapshot?> =
        weatherDao.observeSnapshot().map { entity -> entity?.toDomain() }

    override suspend fun refresh(): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val dto = weatherApi.oneCall(
                lat = DEMO_LATITUDE,
                lon = DEMO_LONGITUDE,
                appId = "demo",
            )
            weatherDao.upsert(dto.toEntity())
        }
    }

    companion object {
        private const val DEMO_LATITUDE = 33.44
        private const val DEMO_LONGITUDE = -94.04
    }
}
