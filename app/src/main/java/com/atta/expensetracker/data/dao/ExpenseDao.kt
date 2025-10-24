package com.atta.expensetracker.data.dao

import androidx.room.*
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseStatus
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE status = :status ORDER BY date DESC")
    fun getExpensesByStatus(status: ExpenseStatus): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getExpensesByDateRange(startDate: LocalDateTime, endDate: LocalDateTime): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE category = :category ORDER BY date DESC")
    fun getExpensesByCategory(category: String): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE account = :account ORDER BY date DESC")
    fun getExpensesByAccount(account: String): Flow<List<Expense>>

    @Query("SELECT SUM(amount) FROM expenses WHERE date BETWEEN :startDate AND :endDate AND status = 'CONFIRMED'")
    suspend fun getTotalExpensesByDateRange(startDate: LocalDateTime, endDate: LocalDateTime): Double?

    @Query("SELECT category, SUM(amount) as total FROM expenses WHERE date BETWEEN :startDate AND :endDate AND status = 'CONFIRMED' GROUP BY category")
    suspend fun getExpensesByCategoryForDateRange(startDate: LocalDateTime, endDate: LocalDateTime): List<CategoryExpense>

    @Insert
    suspend fun insertExpense(expense: Expense): Long

    @Update
    suspend fun updateExpense(expense: Expense)

    @Delete
    suspend fun deleteExpense(expense: Expense)

    @Query("DELETE FROM expenses WHERE id = :id")
    suspend fun deleteExpenseById(id: Long)
}

data class CategoryExpense(
    val category: String,
    val total: Double
)