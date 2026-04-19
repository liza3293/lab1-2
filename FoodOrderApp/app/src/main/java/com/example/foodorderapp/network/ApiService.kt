package com.example.foodorderapp.network

import com.example.foodorderapp.model.Food
import kotlinx.coroutines.delay

/**
 * API CONTRACT (REST)

1. GET /foods
- повертає: List<Food>

2. GET /foods/{id}
- повертає: Food

3. POST /foods
- приймає: Food
- повертає: Food
 */

class ApiService {

    suspend fun getFoods(): List<Food> {
        delay(1000)
        return listOf(
            Food(1, "Бургер", 120.0, "Мок API", 4.5)
        )
    }

    suspend fun getFood(id: Int): Food {
        delay(500)
        return Food(id, "Mock Food", 100.0, "З сервера", 4.0)
    }

    suspend fun createFood(food: Food): Food {
        delay(500)
        return food
    }
}