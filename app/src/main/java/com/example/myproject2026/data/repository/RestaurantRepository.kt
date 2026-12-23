package com.example.myproject2026.data.repository

import com.example.myproject2026.data.SampleData
import com.example.myproject2026.data.model.Restaurant

class RestaurantRepository {
    fun getRestaurants(): List<Restaurant> = SampleData.restaurants

    fun getById(id: String): Restaurant? =
        SampleData.restaurants.firstOrNull { it.id == id }
}