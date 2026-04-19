package com.example.foodorderapp.model
import java.util.Date

/** Категорія (Бургери, Напої і т.д.) */
data class Category(
    val id: Int,
    val title: String,
    val imageRes: String,
    val isActive: Boolean
)

/** Страва */
data class Food(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val rating: Double,
    val createdAt: Date = Date(),
    val syncStatus: String = "synced"
)

/** Тестові дані */
object MockData {
    val items = listOf(
        Food(1, "Чізбургер", 150.0, "Сир та яловичина", 4.8),
        Food(2, "Піца", 220.0, "Моцарела та томати", 4.9),
        Food(3, "Кола", 45.0, "Напій 0.5л", 4.5),
        Food(4, "ЧІЗБУРГЕР 999", 999.0, "TEST", 1.0)
    )
}