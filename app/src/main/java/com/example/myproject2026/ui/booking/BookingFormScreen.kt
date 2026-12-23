package com.example.myproject2026.ui.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myproject2026.data.model.Restaurant

@Composable
fun BookingFormScreen(
    restaurant: Restaurant,
    onBack: () -> Unit,
    onSubmit: (date: String, time: String, guests: Int) -> Unit
) {
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var guests by remember { mutableIntStateOf(2) }
    var error by remember { mutableStateOf("") }

    val timeSlots = listOf("18:00", "18:30", "19:00", "19:30", "20:00", "20:30", "21:00")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Text("←", style = MaterialTheme.typography.headlineSmall) }
            Text("Бронирование", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(Modifier.height(8.dp))
        Text(restaurant.name, color = MaterialTheme.colorScheme.secondary)

        Spacer(Modifier.height(20.dp))
        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text("Дата (ДД.ММ.ГГГГ)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(16.dp))
        Text("Время", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            timeSlots.forEach { slot ->
                FilterChip(
                    selected = time == slot,
                    onClick = { time = slot },
                    label = { Text(slot) }
                )
            }
        }

        Spacer(Modifier.height(16.dp))
        Text("Гости", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(onClick = { if (guests > 1) guests-- }) { Text("−") }
            Text("$guests", Modifier.padding(horizontal = 24.dp),
                style = MaterialTheme.typography.titleLarge)
            OutlinedButton(onClick = { if (guests < 12) guests++ }) { Text("+") }
        }

        Spacer(Modifier.height(24.dp))
        Button(
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = MaterialTheme.shapes.medium,
            onClick = {
                if (date.isBlank() || time.isBlank()) {
                    error = "Укажите дату и время."
                } else {
                    error = ""
                    onSubmit(date.trim(), time, guests)
                }
            }
        ) {
            Text("Подтвердить бронь", style = MaterialTheme.typography.titleMedium)
        }
        if (error.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(error, color = MaterialTheme.colorScheme.error)
        }
    }
}