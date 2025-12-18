package com.example.fatsecretapp.domain.model

data class FoodItem(
    val id: Long = 0,
    val name: String,
    val calories: Int, // per 100g
    val proteins: Double,
    val fats: Double,
    val carbs: Double
)