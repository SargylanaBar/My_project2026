package com.example.myproject2026.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myproject2026.data.model.Booking   // ← добавлен импорт
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BookingViewModel : ViewModel() {
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun validateAndSubmit(date: String, time: String, guests: Int, onSuccess: (Booking) -> Unit) {
        if (date.isBlank() || time.isBlank() || guests < 1) {
            _error.value = "Укажите дату, время и количество гостей."
            return
        }
        _error.value = null
        onSuccess(Booking(restaurantName = "", date = date, time = time, guests = guests))
    }
}