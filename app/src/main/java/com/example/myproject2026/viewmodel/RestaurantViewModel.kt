package com.example.myproject2026.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myproject2026.data.model.Review
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RestaurantViewModel : ViewModel() {
    private val firestore = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    private var listener: ListenerRegistration? = null

    fun observeReviews(restaurantId: String) {
        listener?.remove()
        listener = firestore
            .collection("restaurants")
            .document(restaurantId)
            .collection("reviews")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    _message.value = "Ошибка загрузки: ${error.localizedMessage}"
                    return@addSnapshotListener
                }
                _reviews.value = snapshot?.documents?.mapNotNull { doc ->
                    val author = doc.getString("author") ?: return@mapNotNull null
                    val text = doc.getString("text") ?: return@mapNotNull null
                    val rating = doc.getLong("rating")?.toInt() ?: return@mapNotNull null
                    Review(author = author, rating = rating, text = text)
                } ?: emptyList()
            }
    }

    fun submitReview(restaurantId: String, rating: Int, text: String) {
        val user = auth.currentUser ?: run {
            _message.value = "Войдите в аккаунт, чтобы оставить отзыв."
            return
        }
        if (text.isBlank()) {
            _message.value = "Напишите текст отзыва."
            return
        }
        firestore
            .collection("restaurants")
            .document(restaurantId)
            .collection("reviews")
            .add(
                mapOf(
                    "uid" to user.uid,
                    "author" to (user.email ?: "Гость"),
                    "rating" to rating,
                    "text" to text,
                    "createdAt" to FieldValue.serverTimestamp()
                )
            )
            .addOnSuccessListener { _message.value = "Отзыв опубликован." }
            .addOnFailureListener {
                _message.value = "Не удалось отправить отзыв: ${it.localizedMessage}"
            }
    }

    fun clearMessage() { _message.value = null }

    override fun onCleared() {
        listener?.remove()
    }
}