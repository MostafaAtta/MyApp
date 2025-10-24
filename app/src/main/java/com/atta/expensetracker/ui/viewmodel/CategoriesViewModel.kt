package com.atta.expensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.data.entity.Category
import com.atta.expensetracker.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoriesViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    val categories = categoryRepository.getAllCategories()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        // Initialize default categories if none exist
        viewModelScope.launch {
            val existingCategories = categoryRepository.getDefaultCategories()
            if (existingCategories.isEmpty()) {
                initializeDefaultCategories()
            }
        }
    }

    private suspend fun initializeDefaultCategories() {
        val defaultCategories = listOf(
            Category(name = "Groceries", color = "#4CAF50", isDefault = true),
            Category(name = "Transport", color = "#2196F3", isDefault = true),
            Category(name = "Food & Drinks", color = "#FF9800", isDefault = true),
            Category(name = "Rent & Bills", color = "#9C27B0", isDefault = true),
            Category(name = "Entertainment", color = "#009688", isDefault = true),
            Category(name = "Health", color = "#F44336", isDefault = true),
            Category(name = "Others", color = "#607D8B", isDefault = true)
        )
        
        defaultCategories.forEach { category ->
            categoryRepository.insertCategory(category)
        }
    }

    fun addCategory(category: Category) {
        viewModelScope.launch {
            categoryRepository.insertCategory(category)
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch {
            categoryRepository.updateCategory(category)
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            categoryRepository.deleteCategory(category)
        }
    }
}