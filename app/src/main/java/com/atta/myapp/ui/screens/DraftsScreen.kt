package com.atta.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.myapp.ui.vm.ExpenseViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun DraftsScreen() {
    val vm: ExpenseViewModel = hiltViewModel()
    val drafts = vm.drafts.collectAsState()
    Column {
        Text("Draft Expenses")
        LazyColumn {
            items(drafts.value) { exp ->
                Column {
                    Text("Amount: ${exp.amount}")
                    Text("Merchant: ${exp.merchant ?: ""}")
                    Button(onClick = {
                        CoroutineScope(Dispatchers.IO).launch {
                            vm.confirmDraft(expense = exp, categoryId = null, accountId = null, description = null)
                        }
                    }) { Text("Confirm") }
                }
            }
        }
    }
}
