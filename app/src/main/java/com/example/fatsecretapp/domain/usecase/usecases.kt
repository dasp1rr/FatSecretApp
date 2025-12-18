package com.example.fatsecretapp.domain.usecase

import com.example.fatsecretapp.domain.model.*
import com.example.fatsecretapp.domain.repository.TrackerRepository
import java.time.LocalDate
import javax.inject.Inject

class AddFoodItemUseCase @Inject constructor(private val repository: TrackerRepository) {
    suspend operator fun invoke(food: FoodItem) = repository.insertFood(food)
}

class GetAllFoodsUseCase @Inject constructor(private val repository: TrackerRepository) {
    operator fun invoke() = repository.getAllFoods()
}

class GetMealsForDateUseCase @Inject constructor(private val repository: TrackerRepository) {
    operator fun invoke(date: LocalDate) = repository.getMealsForDate(date)
}

class CreateMealUseCase @Inject constructor(private val repository: TrackerRepository) {
    suspend operator fun invoke(meal: Meal) = repository.createMeal(meal)
}

class AddFoodEntryToMealUseCase @Inject constructor(private val repository: TrackerRepository) {
    suspend operator fun invoke(mealId: Long, foodId: Long, amount: Int) {
        repository.addEntryToMeal(mealId, foodId, amount)
    }
}

class CalculateDailyTotalsUseCase @Inject constructor() {
    operator fun invoke(meals: List<Meal>): DailyNutrients {
        var cal = 0
        var pro = 0.0
        var fat = 0.0
        var car = 0.0

        meals.forEach { meal ->
            meal.entries.forEach { entry ->
                cal += entry.calories
                pro += entry.proteins
                fat += entry.fats
                car += entry.carbs
            }
        }
        return DailyNutrients(cal, pro, fat, car)
    }
}

class GetUserUseCase @Inject constructor(private val repository: TrackerRepository) {
    operator fun invoke() = repository.getUserFlow()
}

class SaveUserUseCase @Inject constructor(private val repository: TrackerRepository) {
    suspend operator fun invoke(user: User) = repository.saveUser(user)
}