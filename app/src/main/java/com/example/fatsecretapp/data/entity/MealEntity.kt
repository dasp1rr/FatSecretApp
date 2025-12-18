package com.example.fatsecretapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "meals")
data class MealEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dateString: String,
    val type: String
)