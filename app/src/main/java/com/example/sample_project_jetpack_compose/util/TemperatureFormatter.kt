package com.example.sample_project_jetpack_compose.util

import java.util.Locale

fun formatKelvin(kelvin: Double, useCelsius: Boolean): String =
    if (useCelsius) {
        val celsius = kelvin - 273.15
        String.format(Locale.getDefault(), "%.1f °C", celsius)
    } else {
        val fahrenheit = (kelvin - 273.15) * 9.0 / 5.0 + 32.0
        String.format(Locale.getDefault(), "%.1f °F", fahrenheit)
    }
