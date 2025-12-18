package com.example.fatsecretapp.data

import androidx.room.*
import com.example.fatsecretapp.data.entity.*
import kotlinx.coroutines.flow.Flow

data class MealEntryWithFood(
    @Embedded val entry: MealEntryEntity,
    @Relation(parentColumn = "foodItemId", entityColumn = "id")
    val food: FoodEntity
)

data class MealWithEntriesPOJO(
    @Embedded val meal: MealEntity,
    @Relation(entity = MealEntryEntity::class, parentColumn = "id", entityColumn = "mealId")
    val entries: List<MealEntryWithFood>
)

@Dao
interface TrackerDao {
    // User
    @Query("SELECT * FROM users WHERE id = 1")
    fun getUser(): Flow<UserEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    // Food
    @Query("SELECT * FROM foods")
    fun getAllFoods(): Flow<List<FoodEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFood(food: FoodEntity)

    // Meals
    @Transaction
    @Query("SELECT * FROM meals WHERE dateString = :date")
    fun getMealsWithEntries(date: String): Flow<List<MealWithEntriesPOJO>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeal(meal: MealEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: MealEntryEntity)
}

@Database(entities = [UserEntity::class, FoodEntity::class, MealEntity::class, MealEntryEntity::class], version = 1)
abstract class TrackerDatabase : RoomDatabase() {
    abstract fun dao(): TrackerDao
}