package com.example.sample_project_jetpack_compose.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

fun formatEpochDay(epochSeconds: Long, timezone: String): String {
    val formatter = SimpleDateFormat("EEE, MMM d", Locale.getDefault())
    formatter.timeZone = TimeZone.getTimeZone(timezone)
    return formatter.format(Date(epochSeconds * 1000))
}
