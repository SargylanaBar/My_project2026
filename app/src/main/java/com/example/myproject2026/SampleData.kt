package com.example.myproject2026.data

import com.example.myproject2026.data.model.Restaurant

object SampleData {
    val restaurants = listOf(
        Restaurant(
            id = "rest_1",
            name = "Ресторан «Пример1»",
            cuisine = "Европейская кухня",
            description = "Уютное место для обеда и ужина. Здесь можно попробовать горячие блюда и десерты.",
            address = "улица Ленина, 1"
        ),
        Restaurant(
            id = "rest_2",
            name = "Ресторан «Пример2»",
            cuisine = "Азиатская кухня",
            description = "Суши, роллы, рамены, томьямы и т.д.",
            address = "пр. Михаила Николаева, 2"
        ),
        Restaurant(
            id = "rest_3",
            name = "Ресторан «Пример3»",
            cuisine = "Итальянская кухня",
            description = "Пицца и другие блюда для всей семьи.",
            address = "улица Чернышевского, 3"
        )
    )
}