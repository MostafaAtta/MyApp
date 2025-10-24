package com.atta.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.myapp.data.entity.AccountEntity
import com.atta.myapp.ui.vm.AccountViewModel
import kotlinx.coroutines.launch

@Composable
fun AccountsScreen() {
    val vm: AccountViewModel = hiltViewModel()
    val accounts = vm.accounts.collectAsState()
    var newName by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column {
        OutlinedTextField(value = newName, onValueChange = { newName = it }, label = { Text("New account") })
        Button(onClick = {
            val name = newName.trim()
            if (name.isNotEmpty()) {
                scope.launch { vm.add(name); newName = "" }
            }
        }) { Text("Add") }
        LazyColumn {
            items(accounts.value) { item: AccountEntity ->
                Text(item.name)
                Button(onClick = { scope.launch { vm.delete(item) } }) { Text("Delete") }
            }
        }
    }
}
