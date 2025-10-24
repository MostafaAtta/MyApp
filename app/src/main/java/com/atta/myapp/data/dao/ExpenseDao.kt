package com.atta.myapp.data.dao

import androidx.room.*
import com.atta.myapp.data.entity.ExpenseEntity
import com.atta.myapp.data.model.ExpenseStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses WHERE date BETWEEN :start AND :end ORDER BY date DESC")
    fun observeByDateRange(start: Long, end: Long): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE status = :status ORDER BY date DESC")
    fun observeByStatus(status: ExpenseStatus): Flow<List<ExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: ExpenseEntity): Long

    @Update
    suspend fun update(expense: ExpenseEntity)

    @Delete
    suspend fun delete(expense: ExpenseEntity)

    @Query("SELECT SUM(amount) FROM expenses WHERE date BETWEEN :start AND :end AND status = 'CONFIRMED'")
    fun observeTotalConfirmedInRange(start: Long, end: Long): Flow<Double?>

    data class CategoryTotal(
        val categoryId: Long?,
        val total: Double
    )

    @Query(
        "SELECT categoryId AS categoryId, SUM(amount) AS total FROM expenses " +
        "WHERE date BETWEEN :start AND :end AND status = 'CONFIRMED' GROUP BY categoryId"
    )
    fun observeCategoryTotals(start: Long, end: Long): Flow<List<CategoryTotal>>
}
