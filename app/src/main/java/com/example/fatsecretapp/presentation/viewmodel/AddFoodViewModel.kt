package com.example.fatsecretapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fatsecretapp.domain.model.FoodItem
import com.example.fatsecretapp.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddFoodViewModel @Inject constructor(
    private val getAllFoodsUseCase: GetAllFoodsUseCase,
    private val addFoodEntryToMealUseCase: AddFoodEntryToMealUseCase,
    private val addFoodItemUseCase: AddFoodItemUseCase // Для создания новой еды
) : ViewModel() {

    val foods: StateFlow<List<FoodItem>> = getAllFoodsUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onFoodSelected(mealId: Long, food: FoodItem, grams: Int) {
        viewModelScope.launch {
            addFoodEntryToMealUseCase(mealId, food.id, grams)
            // После добавления можно послать event навигации "Назад"
        }
    }

    fun onCreateNewFood(name: String, cal: Int, pro: Double, fat: Double, carb: Double) {
        viewModelScope.launch {
            addFoodItemUseCase(FoodItem(name = name, calories = cal, proteins = pro, fats = fat, carbs = carb))
        }
    }
}