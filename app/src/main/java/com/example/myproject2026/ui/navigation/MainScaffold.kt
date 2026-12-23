package com.example.myproject2026.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.myproject2026.data.model.Booking
import com.example.myproject2026.data.model.Restaurant
import com.example.myproject2026.data.repository.RestaurantRepository
import com.example.myproject2026.ui.bookings.BookingsScreen
import com.example.myproject2026.ui.map.MapScreen
import com.example.myproject2026.ui.profile.ProfileScreen
import com.example.myproject2026.ui.restaurants.RestaurantListScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun MainScaffold(
    currentPage: AppPage,
    onPageChange: (AppPage) -> Unit,
    onOpenRestaurant: (Restaurant) -> Unit,
    onSignOut: () -> Unit,
    bookings: List<Booking>,
    favoriteIds: Set<String>,
    onToggleFavorite: (Restaurant) -> Unit,
    onRemoveFavorite: (Restaurant) -> Unit,
    restaurants: List<Restaurant>,
    email: String
) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                AppPage.values().forEach { page ->
                    NavigationBarItem(
                        selected = currentPage == page,
                        onClick = { onPageChange(page) },
                        icon = { Icon(page.icon, contentDescription = page.title) },
                        label = { Text(page.title) }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (currentPage) {
            AppPage.Restaurants -> RestaurantListScreen(
                title = "Выберите ресторан",
                restaurantList = restaurants,
                favoriteIds = favoriteIds,
                contentPadding = innerPadding,
                onOpenRestaurant = onOpenRestaurant,
                onToggleFavorite = onToggleFavorite
            )
            AppPage.Map -> MapScreen(contentPadding = innerPadding)
            AppPage.Favorites -> RestaurantListScreen(
                title = "Избранное",
                restaurantList = restaurants.filter { it.id in favoriteIds },
                favoriteIds = favoriteIds,
                contentPadding = innerPadding,
                onOpenRestaurant = onOpenRestaurant,
                onToggleFavorite = onRemoveFavorite
            )
            AppPage.Bookings -> BookingsScreen(
                bookings = bookings,
                contentPadding = innerPadding
            )
            AppPage.Profile -> ProfileScreen(
                email = email,
                contentPadding = innerPadding,
                onSignOut = onSignOut
            )
        }
    }
}