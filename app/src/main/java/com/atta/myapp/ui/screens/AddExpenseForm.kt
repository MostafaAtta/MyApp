package com.atta.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.myapp.data.model.ExpenseSource
import com.atta.myapp.ui.vm.AccountViewModel
import com.atta.myapp.ui.vm.CategoryViewModel
import com.atta.myapp.ui.vm.ExpenseViewModel
import kotlinx.coroutines.launch

@Composable
fun AddExpenseForm() {
    val expenseVm: ExpenseViewModel = hiltViewModel()
    val categoryVm: CategoryViewModel = hiltViewModel()
    val accountVm: AccountViewModel = hiltViewModel()

    val categories = categoryVm.categories.collectAsState()
    val accounts = accountVm.accounts.collectAsState()

    var amountText by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedCategoryIndex by remember { mutableStateOf(0) }
    var selectedAccountIndex by remember { mutableStateOf(0) }
    val scope = rememberCoroutineScope()

    Column(Modifier.fillMaxWidth()) {
        OutlinedTextField(value = amountText, onValueChange = { amountText = it }, label = { Text("Amount") })
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") })
        // Simplified selection: pick first available for MVP
        Text("Category: ${categories.value.getOrNull(selectedCategoryIndex)?.name ?: ""}")
        Text("Account: ${accounts.value.getOrNull(selectedAccountIndex)?.name ?: ""}")

        Button(onClick = {
            val amount = amountText.toDoubleOrNull() ?: return@Button
            val categoryId = categories.value.getOrNull(selectedCategoryIndex)?.id
            val accountId = accounts.value.getOrNull(selectedAccountIndex)?.id
            scope.launch {
                expenseVm.addConfirmed(
                    amount = amount,
                    categoryId = categoryId,
                    accountId = accountId,
                    date = System.currentTimeMillis(),
                    description = description.ifBlank { null },
                    merchant = null,
                    source = ExpenseSource.MANUAL
                )
                amountText = ""
                description = ""
            }
        }) { Text("Save") }
    }
}
