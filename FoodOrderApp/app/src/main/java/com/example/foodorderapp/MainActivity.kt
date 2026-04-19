package com.example.foodorderapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import com.example.foodorderapp.navigation.AppNavigation // Зверни увагу на цей імпорт
import com.example.foodorderapp.ui.theme.FoodOrderAppTheme
import com.example.foodorderapp.data.FoodStorage
import com.example.foodorderapp.model.MockData

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val storage = FoodStorage(this)

        // якщо перший запуск — зберегти mock дані
        if (storage.getFoods().isEmpty()) {
            storage.saveFoods(MockData.items)
        }

        setContent {
            FoodOrderAppTheme {
                AppNavigation()
            }
        }
    }
}