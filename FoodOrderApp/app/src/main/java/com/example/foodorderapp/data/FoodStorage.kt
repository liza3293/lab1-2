package com.example.foodorderapp.data

import android.content.Context
import com.example.foodorderapp.model.Food
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FoodStorage(context: Context) {

    private val prefs = context.getSharedPreferences("food_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    private val key = "foods"

    // Зберегти список
    fun saveFoods(list: List<Food>) {
        val json = gson.toJson(list)
        prefs.edit().putString(key, json).apply()
    }

    // Отримати список
    fun getFoods(): List<Food> {
        val json = prefs.getString(key, null) ?: return emptyList()
        val type = object : TypeToken<List<Food>>() {}.type
        return gson.fromJson(json, type)
    }

    // Отримати один
    fun getFoodById(id: Int): Food? {
        return getFoods().find { it.id == id }
    }

    // Видалити
    fun deleteFood(id: Int) {
        val updated = getFoods().filterNot { it.id == id }
        saveFoods(updated)
    }
}