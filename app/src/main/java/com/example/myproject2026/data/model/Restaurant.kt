package com.example.myproject2026.data.model

data class Restaurant(
    val id: String = "",
    val name: String = "",
    val cuisine: String = "",
    val description: String = "",
    val address: String = "",
    val imageUrl: String = "",
    val reviews: List<Review> = emptyList()
)