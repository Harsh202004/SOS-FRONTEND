package com.smartsos.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class AppDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    data object Home : AppDestination("home", "Home", Icons.Default.Home)
    data object Contacts : AppDestination("contacts", "Contacts", Icons.Default.Person)
    data object Permissions : AppDestination("permissions", "Permissions", Icons.AutoMirrored.Filled.List)
    data object Settings : AppDestination("settings", "Settings", Icons.Default.Settings)
}

val appDestinations = listOf(
    AppDestination.Home,
    AppDestination.Contacts,
    AppDestination.Permissions,
    AppDestination.Settings
)
