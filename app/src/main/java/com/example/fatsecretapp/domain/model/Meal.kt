package com.example.fatsecretapp.domain.model

import java.time.LocalDate

enum class MealType { BREAKFAST, LUNCH, DINNER, SNACK }

data class Meal(
    val id: Long = 0,
    val date: LocalDate,
    val type: MealType,
    val entries: List<MealEntry> = emptyList()
)