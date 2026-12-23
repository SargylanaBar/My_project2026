package com.example.myproject2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.myproject2026.data.model.Booking
import com.example.myproject2026.data.model.Restaurant
import com.example.myproject2026.data.repository.RestaurantRepository
import com.example.myproject2026.ui.auth.LoginScreen
import com.example.myproject2026.ui.booking.BookingFormScreen
import com.example.myproject2026.ui.navigation.AppPage
import com.example.myproject2026.ui.navigation.MainScaffold
import com.example.myproject2026.ui.restaurants.RestaurantDetailsScreen
import com.example.myproject2026.ui.theme.RestaurantTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RestaurantTheme {
                Surface(Modifier.fillMaxSize()) {
                    RestaurantApp()
                }
            }
        }
    }
}

@Composable
fun RestaurantApp() {
    val auth = remember { FirebaseAuth.getInstance() }
    val repo = remember { RestaurantRepository() }

    var signedIn by remember { mutableStateOf(auth.currentUser != null) }
    var currentPage by remember { mutableStateOf(AppPage.Restaurants) }
    var selectedRestaurant by remember { mutableStateOf<Restaurant?>(null) }
    var bookingRestaurant by remember { mutableStateOf<Restaurant?>(null) }

    val favoriteIds = remember { mutableStateListOf<String>() }
    val bookings = remember { mutableStateListOf<Booking>() }

    if (!signedIn) {
        LoginScreen(onLoginSuccess = { signedIn = true })
        return
    }

    val toBook = bookingRestaurant
    val toView = selectedRestaurant

    when {
        toBook != null -> BookingFormScreen(
            restaurant = toBook,
            onBack = { bookingRestaurant = null },
            onSubmit = { date, time, guests ->
                bookings.add(
                    Booking(
                        id = "booking_${System.currentTimeMillis()}",
                        restaurantName = toBook.name,
                        date = date,
                        time = time,
                        guests = guests
                    )
                )
                bookingRestaurant = null
                selectedRestaurant = null
                currentPage = AppPage.Bookings
            }
        )

        toView != null -> RestaurantDetailsScreen(
            restaurant = toView,
            isFavorite = toView.id in favoriteIds,
            onBack = { selectedRestaurant = null },
            onToggleFavorite = {
                if (toView.id in favoriteIds) favoriteIds.remove(toView.id)
                else favoriteIds.add(toView.id)
            },
            onBook = { bookingRestaurant = toView }
        )

        else -> MainScaffold(
            currentPage = currentPage,
            onPageChange = { currentPage = it },
            onOpenRestaurant = { selectedRestaurant = it },
            onSignOut = {
                auth.signOut()
                signedIn = false
                currentPage = AppPage.Restaurants
            },
            bookings = bookings.toList(),
            favoriteIds = favoriteIds.toSet(),
            onToggleFavorite = { r ->
                if (r.id in favoriteIds) favoriteIds.remove(r.id) else favoriteIds.add(r.id)
            },
            onRemoveFavorite = { r -> favoriteIds.remove(r.id) },
            restaurants = repo.getRestaurants(),
            email = auth.currentUser?.email ?: "Email не указан"
        )
    }
}