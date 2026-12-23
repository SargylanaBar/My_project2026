package com.example.myproject2026.ui.map

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myproject2026.ui.components.EmptyState

@Composable
fun MapScreen(contentPadding: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(contentPadding)
            .padding(20.dp)
    ) {
        Text("Карта ресторанов", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        EmptyState(
            icon = "🗺️",
            title = "Карта скоро появится",
            subtitle = "Пока смотрите рестораны на вкладке «Рестораны»"
        )
    }
}