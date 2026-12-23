package com.example.myproject2026.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Restaurants : Screen("restaurants")
    object RestaurantDetails : Screen("restaurant/{restaurantId}") {
        fun create(restaurantId: String) = "restaurant/$restaurantId"
    }
    object Booking : Screen("booking/{restaurantId}") {
        fun create(restaurantId: String) = "booking/$restaurantId"
    }
    object Bookings : Screen("bookings")
    object Favorites : Screen("favorites")
    object Map : Screen("map")
    object Profile : Screen("profile")
}