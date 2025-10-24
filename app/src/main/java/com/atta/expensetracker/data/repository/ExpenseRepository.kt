package com.atta.expensetracker.data.repository

import com.atta.expensetracker.data.dao.ExpenseDao
import com.atta.expensetracker.data.dao.CategoryExpense
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseStatus
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepository @Inject constructor(
    private val expenseDao: ExpenseDao
) {
    fun getAllExpenses(): Flow<List<Expense>> = expenseDao.getAllExpenses()

    fun getExpensesByStatus(status: ExpenseStatus): Flow<List<Expense>> = 
        expenseDao.getExpensesByStatus(status)

    fun getExpensesByDateRange(startDate: LocalDateTime, endDate: LocalDateTime): Flow<List<Expense>> = 
        expenseDao.getExpensesByDateRange(startDate, endDate)

    fun getExpensesByCategory(category: String): Flow<List<Expense>> = 
        expenseDao.getExpensesByCategory(category)

    fun getExpensesByAccount(account: String): Flow<List<Expense>> = 
        expenseDao.getExpensesByAccount(account)

    suspend fun getTotalExpensesByDateRange(startDate: LocalDateTime, endDate: LocalDateTime): Double? = 
        expenseDao.getTotalExpensesByDateRange(startDate, endDate)

    suspend fun getExpensesByCategoryForDateRange(startDate: LocalDateTime, endDate: LocalDateTime): List<CategoryExpense> = 
        expenseDao.getExpensesByCategoryForDateRange(startDate, endDate)

    suspend fun insertExpense(expense: Expense): Long = expenseDao.insertExpense(expense)

    suspend fun updateExpense(expense: Expense) = expenseDao.updateExpense(expense)

    suspend fun deleteExpense(expense: Expense) = expenseDao.deleteExpense(expense)

    suspend fun deleteExpenseById(id: Long) = expenseDao.deleteExpenseById(id)
}