package com.atta.myapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.atta.myapp.ui.screens.AddExpenseScreen
import com.atta.myapp.ui.screens.DashboardScreen
import com.atta.myapp.ui.screens.DraftsScreen
import com.atta.myapp.ui.screens.AccountsScreen
import com.atta.myapp.ui.screens.CategoriesScreen
import com.atta.myapp.ui.components.BottomBar

object Destinations {
    const val DASHBOARD = "dashboard"
    const val ADD = "add"
    const val DRAFTS = "drafts"
    const val CATEGORIES = "categories"
    const val ACCOUNTS = "accounts"
    const val SETTINGS = "settings"
}

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    Scaffold(bottomBar = { BottomBar(navController) }) { padding ->
        NavHost(navController, startDestination = Destinations.DASHBOARD) {
            composable(Destinations.DASHBOARD) { DashboardScreen() }
            composable(Destinations.ADD) { AddExpenseScreen() }
            composable(Destinations.DRAFTS) { DraftsScreen() }
            composable(Destinations.CATEGORIES) { CategoriesScreen() }
            composable(Destinations.ACCOUNTS) { AccountsScreen() }
            composable(Destinations.SETTINGS) { Text("Settings") }
        }
    }
}
