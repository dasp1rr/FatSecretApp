package com.example.fatsecretapp.domain.model

data class User(
    val id: Int = 1, // Singleton user for this app
    val calorieGoal: Int,
    val proteinGoal: Int,
    val fatGoal: Int,
    val carbGoal: Int
)