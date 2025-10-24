package com.atta.expensetracker.domain.usecase

import com.atta.expensetracker.domain.model.Expense
import com.atta.expensetracker.domain.repository.ExpenseRepository
import javax.inject.Inject

class ManageExpenseUseCase @Inject constructor(
    private val expenseRepository: ExpenseRepository
) {
    
    suspend fun addExpense(expense: Expense): Result<Long> {
        return try {
            val id = expenseRepository.insertExpense(expense)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateExpense(expense: Expense): Result<Unit> {
        return try {
            expenseRepository.updateExpense(expense)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun deleteExpense(expense: Expense): Result<Unit> {
        return try {
            expenseRepository.deleteExpense(expense)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getExpenseById(id: Long): Expense? {
        return expenseRepository.getExpenseById(id)
    }
}