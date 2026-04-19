package com.example.foodorderapp.data

import android.content.Context
import com.example.foodorderapp.model.Food
import com.example.foodorderapp.network.ApiService

// Стратегія: offline-first
class FoodRepository(context: Context) {

    private val storage = FoodStorage(context)
    private val api = ApiService()

    // 1. Читаємо локально
    fun getFoods(): List<Food> {
        return storage.getFoods()
    }

    fun getFoodById(id: Int): Food? {
        return storage.getFoodById(id)
    }

    // 2. Оновлення з API
    suspend fun refreshFoods() {
        try {
            val foodsFromApi = api.getFoods()

            val updated = foodsFromApi.map {
                it.copy(syncStatus = "synced")
            }

            storage.saveFoods(updated)

        } catch (e: Exception) {
            // немає інтернету → працюємо з локальними даними
        }
    }

    fun deleteFood(id: Int) {
        storage.deleteFood(id)
    }
}