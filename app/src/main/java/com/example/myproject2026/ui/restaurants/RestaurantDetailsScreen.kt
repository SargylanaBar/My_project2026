package com.example.myproject2026.ui.restaurants

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myproject2026.data.model.Restaurant
import com.example.myproject2026.ui.components.StarRating
import com.example.myproject2026.viewmodel.RestaurantViewModel

@Composable
fun RestaurantDetailsScreen(
    restaurant: Restaurant,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onBook: () -> Unit,
    vm: RestaurantViewModel = viewModel()
) {
    val reviews by vm.reviews.collectAsStateWithLifecycle()
    val message by vm.message.collectAsStateWithLifecycle()

    var reviewText by remember { mutableStateOf("") }
    var rating by remember { mutableIntStateOf(5) }

    LaunchedEffect(restaurant.id) { vm.observeReviews(restaurant.id) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Text("←", style = MaterialTheme.typography.headlineSmall) }
            Text(restaurant.name, style = MaterialTheme.typography.titleLarge)
        }

        Spacer(Modifier.height(12.dp))
        Text(restaurant.cuisine, color = MaterialTheme.colorScheme.secondary)
        Spacer(Modifier.height(8.dp))
        Text(restaurant.description)
        Spacer(Modifier.height(8.dp))
        Text("Адрес: ${restaurant.address}", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))

        if (reviews.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            val avg = reviews.map { it.rating }.average()
            Text("★ %.1f · %d отзывов".format(avg, reviews.size), color = MaterialTheme.colorScheme.secondary)
        }

        Spacer(Modifier.height(16.dp))
        Button(
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = MaterialTheme.shapes.medium,
            onClick = onBook
        ) {
            Text("Забронировать столик", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = onToggleFavorite
        ) {
            Text(if (isFavorite) "♥ В избранном" else "♡ В избранное")
        }

        Spacer(Modifier.height(24.dp))
        Text("Отзывы", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))

        if (reviews.isEmpty()) {
            Text("Пока нет отзывов. Вы можете оставить первый.",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        } else {
            reviews.forEach { review ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text("${review.author} · ${review.rating}/5", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(review.text)
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        Text("Оставить отзыв", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        StarRating(rating = rating, onRatingChange = { rating = it })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = reviewText,
            onValueChange = { if (it.length <= 1000) reviewText = it },
            label = { Text("Напишите отзыв") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            maxLines = 5
        )
        Spacer(Modifier.height(10.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                vm.submitReview(restaurant.id, rating, reviewText.trim())
                reviewText = ""
            }
        ) {
            Text("Опубликовать отзыв")
        }
        message?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.secondary)
        }

        Spacer(Modifier.height(24.dp))
    }
}