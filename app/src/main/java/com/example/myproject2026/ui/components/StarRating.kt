package com.example.myproject2026.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StarRating(
    rating: Int,
    onRatingChange: ((Int) -> Unit)? = null
) {
    Row {
        (1..5).forEach { star ->
            Text(
                text = if (star <= rating) "★" else "☆",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier
                    .then(
                        if (onRatingChange != null) Modifier.clickable { onRatingChange(star) }
                        else Modifier
                    )
                    .padding(4.dp)
            )
        }
    }
}