package com.atta.expensetracker.data.repository

import com.atta.expensetracker.data.dao.CategoryDao
import com.atta.expensetracker.data.entities.CategoryEntity
import com.atta.expensetracker.domain.model.Category
import com.atta.expensetracker.domain.repository.CategoryRepository
import com.atta.expensetracker.utils.toDomain
import com.atta.expensetracker.utils.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {

    override fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getDefaultCategories(): Flow<List<Category>> {
        return categoryDao.getDefaultCategories().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getCategoryById(id: Long): Category? {
        return categoryDao.getCategoryById(id)?.toDomain()
    }

    override suspend fun getCategoryByName(name: String): Category? {
        return categoryDao.getCategoryByName(name)?.toDomain()
    }

    override suspend fun insertCategory(category: Category): Long {
        return categoryDao.insertCategory(category.toEntity())
    }

    override suspend fun updateCategory(category: Category) {
        categoryDao.updateCategory(category.toEntity())
    }

    override suspend fun deleteCategory(category: Category) {
        categoryDao.deleteCategory(category.toEntity())
    }

    override suspend fun deleteCategoryById(id: Long) {
        categoryDao.deleteCategoryById(id)
    }

    override suspend fun initializeDefaultCategories() {
        val defaultCategories = listOf(
            CategoryEntity(name = "Groceries", color = "#4CAF50", isDefault = true),
            CategoryEntity(name = "Transport", color = "#2196F3", isDefault = true),
            CategoryEntity(name = "Food & Drinks", color = "#FF9800", isDefault = true),
            CategoryEntity(name = "Rent & Bills", color = "#F44336", isDefault = true),
            CategoryEntity(name = "Entertainment", color = "#9C27B0", isDefault = true),
            CategoryEntity(name = "Health", color = "#00BCD4", isDefault = true),
            CategoryEntity(name = "Others", color = "#607D8B", isDefault = true)
        )

        defaultCategories.forEach { category ->
            if (categoryDao.getCategoryByName(category.name) == null) {
                categoryDao.insertCategory(category)
            }
        }
    }
}