package com.example.sample_project_jetpack_compose.data.remote

import com.example.sample_project_jetpack_compose.data.remote.dto.OneCallResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("data/3.0/onecall")
    suspend fun oneCall(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") appId: String,
    ): OneCallResponseDto
}
