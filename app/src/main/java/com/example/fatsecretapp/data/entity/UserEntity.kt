package com.example.fatsecretapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int = 1,
    val calorieGoal: Int,
    val proteinGoal: Int,
    val fatGoal: Int,
    val carbGoal: Int
)