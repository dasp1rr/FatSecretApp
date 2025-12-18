package com.example.fatsecretapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fatsecretapp.domain.model.*
import com.example.fatsecretapp.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class DiaryUiState(
    val currentDate: LocalDate = LocalDate.now(),
    val meals: List<Meal> = emptyList(),
    val dailyNutrients: DailyNutrients = DailyNutrients(0, 0.0, 0.0, 0.0),
    val userGoals: User? = null
)

@HiltViewModel
class DiaryViewModel @Inject constructor(
    private val getMealsForDateUseCase: GetMealsForDateUseCase,
    private val calculateDailyTotalsUseCase: CalculateDailyTotalsUseCase,
    private val createMealUseCase: CreateMealUseCase,
    private val getUserUseCase: GetUserUseCase
) : ViewModel() {

    private val _currentDate = MutableStateFlow(LocalDate.now())

    // Комбинируем Flow даты, приемов пищи и пользователя в один StateFlow
    val uiState: StateFlow<DiaryUiState> = _currentDate.flatMapLatest { date ->
        combine(
            getMealsForDateUseCase(date),
            getUserUseCase()
        ) { meals, user ->
            DiaryUiState(
                currentDate = date,
                meals = meals,
                dailyNutrients = calculateDailyTotalsUseCase(meals),
                userGoals = user
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DiaryUiState()
    )

    fun onDateSelected(date: LocalDate) {
        _currentDate.value = date
    }

    fun onAddMealClicked(type: MealType) {
        viewModelScope.launch {
            // Создаем пустой прием пищи, если его нет, чтобы потом добавить туда еду
            // В реальном приложении логика может быть сложнее (проверка дубликатов)
            val exists = uiState.value.meals.any { it.type == type }
            if (!exists) {
                createMealUseCase(Meal(date = _currentDate.value, type = type))
            }
        }
    }
}