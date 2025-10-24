package com.atta.expensetracker.domain.repository

import com.atta.expensetracker.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    
    fun getAllCategories(): Flow<List<Category>>
    
    fun getDefaultCategories(): Flow<List<Category>>
    
    suspend fun getCategoryById(id: Long): Category?
    
    suspend fun getCategoryByName(name: String): Category?
    
    suspend fun insertCategory(category: Category): Long
    
    suspend fun updateCategory(category: Category)
    
    suspend fun deleteCategory(category: Category)
    
    suspend fun deleteCategoryById(id: Long)
    
    suspend fun initializeDefaultCategories()
}