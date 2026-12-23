package com.example.myproject2026.ui.bookings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myproject2026.data.model.Booking
import com.example.myproject2026.ui.components.EmptyState

@Composable
fun BookingsScreen(
    bookings: List<Booking>,
    contentPadding: PaddingValues
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Text("Мои брони", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        if (bookings.isEmpty()) {
            EmptyState(
                icon = "📅",
                title = "Бронирований пока нет",
                subtitle = "Выберите ресторан и забронируйте столик за пару тапов"
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(bookings, key = { it.id }) { booking ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(booking.restaurantName, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            Text("Дата: ${booking.date}")
                            Text("Время: ${booking.time}")
                            Text("Гостей: ${booking.guests}")
                            Spacer(Modifier.height(4.dp))
                            Text("Ожидает подтверждения",
                                color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
            }
        }
    }
}