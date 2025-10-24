package com.atta.myapp.data.repository

import com.atta.myapp.data.dao.CategoryDao
import com.atta.myapp.data.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepository @Inject constructor(
    private val categoryDao: CategoryDao
) {
    fun observeAll(): Flow<List<CategoryEntity>> = categoryDao.observeAll()

    suspend fun getAll(): List<CategoryEntity> = categoryDao.getAll()

    suspend fun upsert(name: String): Long = categoryDao.upsert(CategoryEntity(name = name))

    suspend fun delete(category: CategoryEntity) = categoryDao.delete(category)
}
