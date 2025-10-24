package com.atta.expensetracker.ui.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Dashboard : Screen("dashboard")
    object AddExpense : Screen("add_expense")
    object EditExpense : Screen("edit_expense/{expenseId}") {
        fun createRoute(expenseId: Long) = "edit_expense/$expenseId"
    }
    object Drafts : Screen("drafts")
    object Categories : Screen("categories")
    object Accounts : Screen("accounts")
    object Settings : Screen("settings")
}
