package com.example.sample_project_jetpack_compose.navigation

import androidx.annotation.StringRes
import com.example.sample_project_jetpack_compose.R

sealed class AppDestination(
    val route: String,
    @StringRes val labelRes: Int,
) {
    data object Home : AppDestination("home", R.string.nav_home)
    data object Notifications : AppDestination("notifications", R.string.nav_notifications)
    data object Profile : AppDestination("profile", R.string.nav_profile)

    companion object {
        val bottomNavDestinations = listOf(Home, Notifications, Profile)
    }
}
