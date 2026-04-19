package com.example.foodorderapp.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.foodorderapp.ui.*
import androidx.compose.foundation.layout.padding

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("list") },
                    label = { Text("Меню") },
                    icon = {}
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("profile") },
                    label = { Text("Профіль") },
                    icon = {}
                )
            }
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "list",
            modifier = Modifier.padding(padding)
        ) {

            composable("list") {
                FoodListScreen {
                    navController.navigate("details/$it")
                }
            }

            composable(
                "details/{foodId}",
                arguments = listOf(navArgument("foodId") {
                    type = NavType.IntType
                })
            ) {
                val id = it.arguments?.getInt("foodId")
                FoodDetailScreen(id) {
                    navController.popBackStack()
                }
            }

            composable("profile") {
                ProfileScreen()
            }
        }
    }
}