package com.atta.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.myapp.ui.vm.ExpenseViewModel
import com.atta.myapp.ui.components.CategoryBreakdownChart

@Composable
fun DashboardScreen() {
    val vm: ExpenseViewModel = hiltViewModel()
    val total = vm.monthlyTotal.collectAsState()
    Column {
        Text("This month total: ${total.value}")
        CategoryBreakdownChart()
    }
}
