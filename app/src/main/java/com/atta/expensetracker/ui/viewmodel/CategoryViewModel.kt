package com.atta.expensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.data.entity.Category
import com.atta.expensetracker.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
) : ViewModel() {
    
    val allCategories: StateFlow<List<Category>> = categoryRepository.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    
    fun insertCategory(category: Category, onComplete: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = categoryRepository.insertCategory(category)
            onComplete(id)
        }
    }
    
    fun updateCategory(category: Category, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            categoryRepository.updateCategory(category)
            onComplete()
        }
    }
    
    fun deleteCategory(category: Category, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            categoryRepository.deleteCategory(category)
            onComplete()
        }
    }
    
    suspend fun getCategoryById(id: Long): Category? {
        return categoryRepository.getCategoryById(id)
    }
}
