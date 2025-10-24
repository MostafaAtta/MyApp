package com.atta.expensetracker.data.dao

import androidx.room.*
import com.atta.expensetracker.data.entities.ExpenseEntity
import com.atta.expensetracker.data.entities.ExpenseStatus
import kotlinx.coroutines.flow.Flow
import java.util.Date

@Dao
interface ExpenseDao {
    
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<ExpenseEntity>>
    
    @Query("SELECT * FROM expenses WHERE status = :status ORDER BY date DESC")
    fun getExpensesByStatus(status: ExpenseStatus): Flow<List<ExpenseEntity>>
    
    @Query("SELECT * FROM expenses WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getExpensesByDateRange(startDate: Date, endDate: Date): Flow<List<ExpenseEntity>>
    
    @Query("SELECT * FROM expenses WHERE categoryId = :categoryId ORDER BY date DESC")
    fun getExpensesByCategory(categoryId: Long): Flow<List<ExpenseEntity>>
    
    @Query("SELECT * FROM expenses WHERE accountId = :accountId ORDER BY date DESC")
    fun getExpensesByAccount(accountId: Long): Flow<List<ExpenseEntity>>
    
    @Query("SELECT SUM(amount) FROM expenses WHERE status = 'CONFIRMED' AND date BETWEEN :startDate AND :endDate")
    fun getTotalExpensesByDateRange(startDate: Date, endDate: Date): Flow<Double?>
    
    @Query("SELECT categoryId, SUM(amount) as total FROM expenses WHERE status = 'CONFIRMED' AND date BETWEEN :startDate AND :endDate GROUP BY categoryId")
    fun getCategoryExpensesByDateRange(startDate: Date, endDate: Date): Flow<List<CategoryExpenseSum>>
    
    @Query("SELECT * FROM expenses WHERE id = :id")
    suspend fun getExpenseById(id: Long): ExpenseEntity?
    
    @Insert
    suspend fun insertExpense(expense: ExpenseEntity): Long
    
    @Update
    suspend fun updateExpense(expense: ExpenseEntity)
    
    @Delete
    suspend fun deleteExpense(expense: ExpenseEntity)
    
    @Query("DELETE FROM expenses WHERE id = :id")
    suspend fun deleteExpenseById(id: Long)
}

data class CategoryExpenseSum(
    val categoryId: Long,
    val total: Double
)