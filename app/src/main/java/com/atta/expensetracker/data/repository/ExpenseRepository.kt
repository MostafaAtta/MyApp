package com.atta.expensetracker.data.repository

import com.atta.expensetracker.data.dao.ExpenseDao
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseStatus
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepository @Inject constructor(
    private val expenseDao: ExpenseDao
) {
    
    fun getAllExpenses(): Flow<List<Expense>> = expenseDao.getAllExpenses()
    
    suspend fun getExpenseById(id: Long): Expense? = expenseDao.getExpenseById(id)
    
    fun getExpensesByStatus(status: ExpenseStatus): Flow<List<Expense>> = 
        expenseDao.getExpensesByStatus(status)
    
    fun getExpensesByDateRange(startDate: Long, endDate: Long): Flow<List<Expense>> =
        expenseDao.getExpensesByDateRange(startDate, endDate)
    
    fun getExpensesByCategory(categoryId: Long): Flow<List<Expense>> =
        expenseDao.getExpensesByCategory(categoryId)
    
    fun getExpensesByAccount(accountId: Long): Flow<List<Expense>> =
        expenseDao.getExpensesByAccount(accountId)
    
    fun getTotalExpensesByDateRange(startDate: Long, endDate: Long): Flow<Double?> =
        expenseDao.getTotalExpensesByDateRange(startDate, endDate)
    
    fun getCategoryTotals(startDate: Long, endDate: Long): Flow<Map<Long, Double>> =
        expenseDao.getCategoryTotals(startDate, endDate)
    
    suspend fun insertExpense(expense: Expense): Long = expenseDao.insertExpense(expense)
    
    suspend fun updateExpense(expense: Expense) = expenseDao.updateExpense(expense)
    
    suspend fun deleteExpense(expense: Expense) = expenseDao.deleteExpense(expense)
    
    suspend fun deleteExpenseById(id: Long) = expenseDao.deleteExpenseById(id)
    
    suspend fun getExpenseCountByStatus(status: ExpenseStatus): Int =
        expenseDao.getExpenseCountByStatus(status)
}
