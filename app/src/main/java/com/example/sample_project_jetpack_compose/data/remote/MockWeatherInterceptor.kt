package com.example.sample_project_jetpack_compose.data.remote

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * Returns the bundled OpenWeather-style JSON for every request on this client.
 * Swap this out when wiring a real API key and network stack.
 */
@Singleton
class MockWeatherInterceptor @Inject constructor(
    @ApplicationContext private val context: Context,
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val json = synchronized(lock) {
            cachedJson ?: context.assets.open(ASSET_NAME).bufferedReader().use { it.readText() }.also {
                cachedJson = it
            }
        }

        return Response.Builder()
            .request(chain.request())
            .protocol(Protocol.HTTP_1_1)
            .code(200)
            .message("OK")
            .body(json.toResponseBody(JSON_MEDIA_TYPE))
            .build()
    }

    companion object {
        private const val ASSET_NAME = "weather_onecall_mock.json"
        private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()
        private val lock = Any()
        private var cachedJson: String? = null
    }
}
