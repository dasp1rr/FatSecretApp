package com.example.fatsecretapp.presentation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.fatsecretapp.domain.model.Meal
import com.example.fatsecretapp.domain.model.MealType
import com.example.fatsecretapp.presentation.viewmodel.DiaryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiaryScreen(
    onNavigateToAddFood: (Long) -> Unit,
    onNavigateToProfile: () -> Unit,
    viewModel: DiaryViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Diary: ${state.currentDate}") },
                actions = {
                    IconButton(onClick = onNavigateToProfile) {
                        Text("Profile")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            // Totals
            TotalsCard(state.dailyNutrients, state.userGoals)
            Spacer(modifier = Modifier.height(16.dp))

            // Meals List
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(MealType.values()) { type ->
                    val meal = state.meals.find { it.type == type }
                    MealCard(
                        type = type,
                        meal = meal,
                        onAddFood = {
                            if (meal == null) {
                                viewModel.onAddMealClicked(type)
                                // Note: In a real app, you'd wait for the ID.
                                // Here assuming optimist UI or simple flow where user clicks "Add" again inside.
                                // Better: viewModel creates meal, returns ID, then navigate.
                            } else {
                                onNavigateToAddFood(meal.id)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TotalsCard(nutrients: com.example.fatsecretapp.domain.model.DailyNutrients, goal: com.example.fatsecretapp.domain.model.User?) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Daily Summary", style = MaterialTheme.typography.titleMedium)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                NutrientValue("Cals", nutrients.calories, goal?.calorieGoal)
                NutrientValue("Pro", nutrients.proteins.toInt(), goal?.proteinGoal)
                NutrientValue("Fat", nutrients.fats.toInt(), goal?.fatGoal)
                NutrientValue("Carb", nutrients.carbs.toInt(), goal?.carbGoal)
            }
        }
    }
}

@Composable
fun NutrientValue(label: String, value: Int, goal: Int?) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.bodySmall)
        Text("$value", style = MaterialTheme.typography.bodyLarge)
        if (goal != null) {
            Text("/$goal", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
fun MealCard(type: MealType, meal: Meal?, onAddFood: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(type.name, style = MaterialTheme.typography.titleMedium)
                if (meal != null) {
                    val cals = meal.entries.sumOf { it.calories }
                    Text("$cals kcal", style = MaterialTheme.typography.bodyMedium)
                }
                IconButton(onClick = onAddFood) {
                    Icon(Icons.Default.Add, "Add Food")
                }
            }
            if (meal != null && meal.entries.isNotEmpty()) {
                meal.entries.forEach { entry ->
                    Row(modifier = Modifier.padding(start = 8.dp, top = 4.dp)) {
                        Text("- ${entry.foodItem.name} (${entry.amountInGrams}g)", modifier = Modifier.weight(1f))
                        Text("${entry.calories} kcal")
                    }
                }
            } else {
                Text("No food logged", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}