package com.atta.expensetracker.domain.repository

import com.atta.expensetracker.domain.model.Expense
import com.atta.expensetracker.domain.model.ExpenseStatus
import kotlinx.coroutines.flow.Flow
import java.util.Date

interface ExpenseRepository {
    
    fun getAllExpenses(): Flow<List<Expense>>
    
    fun getExpensesByStatus(status: ExpenseStatus): Flow<List<Expense>>
    
    fun getExpensesByDateRange(startDate: Date, endDate: Date): Flow<List<Expense>>
    
    fun getExpensesByCategory(categoryId: Long): Flow<List<Expense>>
    
    fun getExpensesByAccount(accountId: Long): Flow<List<Expense>>
    
    fun getTotalExpensesByDateRange(startDate: Date, endDate: Date): Flow<Double>
    
    fun getCategoryExpensesByDateRange(startDate: Date, endDate: Date): Flow<Map<Long, Double>>
    
    suspend fun getExpenseById(id: Long): Expense?
    
    suspend fun insertExpense(expense: Expense): Long
    
    suspend fun updateExpense(expense: Expense)
    
    suspend fun deleteExpense(expense: Expense)
    
    suspend fun deleteExpenseById(id: Long)
}