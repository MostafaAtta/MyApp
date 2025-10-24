package com.atta.expensetracker.data.dao

import androidx.room.*
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    
    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun getAllExpenses(): Flow<List<Expense>>
    
    @Query("SELECT * FROM expenses WHERE id = :id")
    suspend fun getExpenseById(id: Long): Expense?
    
    @Query("SELECT * FROM expenses WHERE status = :status ORDER BY date DESC")
    fun getExpensesByStatus(status: ExpenseStatus): Flow<List<Expense>>
    
    @Query("""
        SELECT * FROM expenses 
        WHERE date >= :startDate AND date <= :endDate 
        ORDER BY date DESC
    """)
    fun getExpensesByDateRange(startDate: Long, endDate: Long): Flow<List<Expense>>
    
    @Query("""
        SELECT * FROM expenses 
        WHERE categoryId = :categoryId 
        ORDER BY date DESC
    """)
    fun getExpensesByCategory(categoryId: Long): Flow<List<Expense>>
    
    @Query("""
        SELECT * FROM expenses 
        WHERE accountId = :accountId 
        ORDER BY date DESC
    """)
    fun getExpensesByAccount(accountId: Long): Flow<List<Expense>>
    
    @Query("""
        SELECT SUM(amount) FROM expenses 
        WHERE status = 'CONFIRMED' 
        AND date >= :startDate AND date <= :endDate
    """)
    fun getTotalExpensesByDateRange(startDate: Long, endDate: Long): Flow<Double?>
    
    @Query("""
        SELECT categoryId, SUM(amount) as total 
        FROM expenses 
        WHERE status = 'CONFIRMED' 
        AND date >= :startDate AND date <= :endDate
        AND categoryId IS NOT NULL
        GROUP BY categoryId
    """)
    fun getCategoryTotals(startDate: Long, endDate: Long): Flow<Map<Long, Double>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: Expense): Long
    
    @Update
    suspend fun updateExpense(expense: Expense)
    
    @Delete
    suspend fun deleteExpense(expense: Expense)
    
    @Query("DELETE FROM expenses WHERE id = :id")
    suspend fun deleteExpenseById(id: Long)
    
    @Query("SELECT COUNT(*) FROM expenses WHERE status = :status")
    suspend fun getExpenseCountByStatus(status: ExpenseStatus): Int
}
