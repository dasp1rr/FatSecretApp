package com.example.fatsecretapp.data.mapper

import com.example.fatsecretapp.data.entity.*
import com.example.fatsecretapp.domain.model.*
import java.time.LocalDate

fun UserEntity.toDomain() = User(id, calorieGoal, proteinGoal, fatGoal, carbGoal)
fun User.toEntity() = UserEntity(id, calorieGoal, proteinGoal, fatGoal, carbGoal)

fun FoodEntity.toDomain() = FoodItem(id, name, calories, proteins, fats, carbs)
fun FoodItem.toEntity() = FoodEntity(id, name, calories, proteins, fats, carbs)

fun MealEntity.toDomain(entries: List<MealEntry>) = Meal(
    id = id,
    date = LocalDate.parse(dateString),
    type = MealType.valueOf(type),
    entries = entries
)