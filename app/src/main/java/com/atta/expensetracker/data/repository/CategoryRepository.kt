package com.atta.expensetracker.data.repository

import com.atta.expensetracker.data.dao.CategoryDao
import com.atta.expensetracker.data.entity.Category
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepository @Inject constructor(
    private val categoryDao: CategoryDao
) {
    
    fun getAllCategories(): Flow<List<Category>> = categoryDao.getAllCategories()
    
    suspend fun getCategoryById(id: Long): Category? = categoryDao.getCategoryById(id)
    
    fun getDefaultCategories(): Flow<List<Category>> = categoryDao.getDefaultCategories()
    
    suspend fun insertCategory(category: Category): Long = categoryDao.insertCategory(category)
    
    suspend fun updateCategory(category: Category) = categoryDao.updateCategory(category)
    
    suspend fun deleteCategory(category: Category) = categoryDao.deleteCategory(category)
    
    suspend fun deleteCategoryById(id: Long) = categoryDao.deleteCategoryById(id)
    
    suspend fun getCategoryCount(): Int = categoryDao.getCategoryCount()
}
