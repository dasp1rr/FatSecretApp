package com.example.fatsecretapp.domain.model

data class MealEntry(
    val id: Long = 0,
    val foodItem: FoodItem,
    val amountInGrams: Int
) {
    val calories: Int get() = ((foodItem.calories * amountInGrams) / 100.0).toInt()
    val proteins: Double get() = (foodItem.proteins * amountInGrams) / 100.0
    val fats: Double get() = (foodItem.fats * amountInGrams) / 100.0
    val carbs: Double get() = (foodItem.carbs * amountInGrams) / 100.0
}