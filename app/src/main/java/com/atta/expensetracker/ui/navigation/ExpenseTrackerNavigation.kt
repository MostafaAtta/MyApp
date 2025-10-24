package com.atta.expensetracker.ui.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.atta.expensetracker.ui.screen.DashboardScreen
import com.atta.expensetracker.ui.screen.AddExpenseScreen
import com.atta.expensetracker.ui.screen.CategoriesScreen
import com.atta.expensetracker.ui.screen.AccountsScreen
import com.atta.expensetracker.ui.screen.DraftsScreen
import com.atta.expensetracker.ui.screen.SettingsScreen
import com.atta.expensetracker.ui.screen.OnboardingScreen

@Composable
fun ExpenseTrackerNavigation(
    navController: NavHostController = rememberNavController()
) {
    var showOnboarding by remember { mutableStateOf(true) }
    
    if (showOnboarding) {
        OnboardingScreen(
            navController = navController,
            onComplete = { showOnboarding = false }
        )
    } else {
        NavHost(
            navController = navController,
            startDestination = "dashboard"
        ) {
            composable("dashboard") {
                DashboardScreen(navController = navController)
            }
            composable("add_expense") {
                AddExpenseScreen(navController = navController)
            }
            composable("categories") {
                CategoriesScreen(navController = navController)
            }
            composable("accounts") {
                AccountsScreen(navController = navController)
            }
            composable("drafts") {
                DraftsScreen(navController = navController)
            }
            composable("settings") {
                SettingsScreen(navController = navController)
            }
        }
    }
}