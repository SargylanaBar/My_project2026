package com.example.myproject2026.ui.restaurants

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myproject2026.data.model.Restaurant
import com.example.myproject2026.ui.components.EmptyState
import com.example.myproject2026.ui.components.RestaurantCard

@Composable
fun RestaurantListScreen(
    title: String,
    restaurantList: List<Restaurant>,
    favoriteIds: Set<String>,
    contentPadding: PaddingValues,
    onOpenRestaurant: (Restaurant) -> Unit,
    onToggleFavorite: (Restaurant) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        if (restaurantList.isEmpty()) {
            EmptyState(
                icon = "♡",
                title = "Пока ничего нет",
                subtitle = "Добавляйте рестораны в избранное, чтобы не потерять"
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(restaurantList, key = { it.id }) { restaurant ->
                    RestaurantCard(
                        restaurant = restaurant,
                        isFavorite = restaurant.id in favoriteIds,
                        onClick = { onOpenRestaurant(restaurant) },
                        onToggleFavorite = { onToggleFavorite(restaurant) }
                    )
                }
            }
        }
    }
}