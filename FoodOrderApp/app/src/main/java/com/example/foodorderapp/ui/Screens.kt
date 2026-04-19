package com.example.foodorderapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.example.foodorderapp.data.FoodStorage
import com.example.foodorderapp.data.FoodRepository
import kotlinx.coroutines.launch

@Composable
fun FoodListScreen(onItemClick: (Int) -> Unit) {
    val context = LocalContext.current
    val repo = FoodRepository(context)
    val foods = repo.getFoods()

    Scaffold(
        topBar = { Text("Меню", modifier = Modifier.padding(16.dp)) }
    ) { padding ->

        Column(modifier = Modifier.padding(padding)) {

            // 🔥 КНОПКА ОНОВЛЕННЯ
            Button(
                onClick = {
                    kotlinx.coroutines.GlobalScope.launch {
                        repo.refreshFoods()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text("Оновити з сервера")
            }

            // 🔽 СПИСОК
            LazyColumn {
                items(foods) { food ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .clickable { onItemClick(food.id) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(food.title)
                            Text("${food.price} грн")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FoodDetailScreen(foodId: Int?, onBack: () -> Unit) {
    val context = LocalContext.current
    val repo = FoodRepository(context)
    val food = repo.getFoodById(foodId ?: -1)

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = onBack) {
            Text("Назад")
        }

        food?.let {
            Text(it.title)
            Text("Ціна: ${it.price}")
            Text("Опис: ${it.description}")
        } ?: Text("Страву не знайдено")
    }
}

@Composable
fun ProfileScreen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Профіль")
        Text("Користувач")
    }
}