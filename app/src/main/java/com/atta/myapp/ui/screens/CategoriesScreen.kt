package com.atta.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.myapp.data.entity.CategoryEntity
import com.atta.myapp.ui.vm.CategoryViewModel
import kotlinx.coroutines.launch

@Composable
fun CategoriesScreen() {
    val vm: CategoryViewModel = hiltViewModel()
    val categories = vm.categories.collectAsState()
    var newName by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Column {
        OutlinedTextField(value = newName, onValueChange = { newName = it }, label = { Text("New category") })
        Button(onClick = {
            val name = newName.trim()
            if (name.isNotEmpty()) {
                scope.launch { vm.add(name); newName = "" }
            }
        }) { Text("Add") }
        LazyColumn {
            items(categories.value) { item: CategoryEntity ->
                Text(item.name)
                Button(onClick = { scope.launch { vm.delete(item) } }) { Text("Delete") }
            }
        }
    }
}
