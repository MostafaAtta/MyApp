package com.atta.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.myapp.ui.vm.ExpenseViewModel
import com.atta.myapp.voice.VoiceExpenseInput

@Composable
fun AddExpenseScreen() {
    val vm: ExpenseViewModel = hiltViewModel()
    Column {
        Text("Add Expense")
        VoiceExpenseInput(vm)
        AddExpenseForm()
    }
}
