package com.example.myproject2026.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppPage(val title: String, val icon: ImageVector) {
    Restaurants("Рестораны", Icons.Default.Restaurant),
    Map("Карта", Icons.Default.Map),
    Favorites("Избранное", Icons.Default.Favorite),
    Bookings("Мои брони", Icons.Default.Event),
    Profile("Профиль", Icons.Default.Person)
}