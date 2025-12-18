package com.example.fatsecretapp.domain.repository

import com.example.fatsecretapp.domain.model.*
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface TrackerRepository {
    fun getUserFlow(): Flow<User?>
    suspend fun saveUser(user: User)

    fun getAllFoods(): Flow<List<FoodItem>>
    suspend fun insertFood(food: FoodItem)

    fun getMealsForDate(date: LocalDate): Flow<List<Meal>>
    suspend fun createMeal(meal: Meal): Long // returns ID
    suspend fun addEntryToMeal(mealId: Long, foodId: Long, amount: Int)
}