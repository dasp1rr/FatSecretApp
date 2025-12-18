package com.example.fatsecretapp.data.repository

import com.example.fatsecretapp.data.TrackerDao
import com.example.fatsecretapp.data.entity.MealEntryEntity
import com.example.fatsecretapp.data.entity.MealEntity
import com.example.fatsecretapp.data.mapper.*
import com.example.fatsecretapp.domain.model.FoodItem
import com.example.fatsecretapp.domain.model.Meal
import com.example.fatsecretapp.domain.model.MealEntry
import com.example.fatsecretapp.domain.model.User
import com.example.fatsecretapp.domain.repository.TrackerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

class TrackerRepositoryImpl @Inject constructor(
    private val dao: TrackerDao
) : TrackerRepository {

    override fun getUserFlow(): Flow<User?> = dao.getUser().map { it?.toDomain() }

    override suspend fun saveUser(user: User) = dao.insertUser(user.toEntity())

    override fun getAllFoods(): Flow<List<FoodItem>> =
        dao.getAllFoods().map { list -> list.map { it.toDomain() } }

    override suspend fun insertFood(food: FoodItem) = dao.insertFood(food.toEntity())

    override fun getMealsForDate(date: LocalDate): Flow<List<Meal>> {
        return dao.getMealsWithEntries(date.toString()).map { pojoList ->
            pojoList.map { mealPojo ->
                val entriesDomain = mealPojo.entries.map { entryWithFood ->
                    MealEntry(
                        id = entryWithFood.entry.id,
                        foodItem = entryWithFood.food.toDomain(),
                        amountInGrams = entryWithFood.entry.amountInGrams
                    )
                }
                mealPojo.meal.toDomain(entriesDomain)
            }
        }
    }

    override suspend fun createMeal(meal: Meal): Long {
        return dao.insertMeal(
            MealEntity(dateString = meal.date.toString(), type = meal.type.name)
        )
    }

    override suspend fun addEntryToMeal(mealId: Long, foodId: Long, amount: Int) {
        dao.insertEntry(MealEntryEntity(mealId = mealId, foodItemId = foodId, amountInGrams = amount))
    }
}