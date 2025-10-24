package com.atta.expensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseStatus
import com.atta.expensetracker.data.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository
) : ViewModel() {
    
    val allExpenses: StateFlow<List<Expense>> = expenseRepository.getAllExpenses()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    
    val draftExpenses: StateFlow<List<Expense>> = 
        expenseRepository.getExpensesByStatus(ExpenseStatus.DRAFT)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    
    private val _selectedExpense = MutableStateFlow<Expense?>(null)
    val selectedExpense: StateFlow<Expense?> = _selectedExpense.asStateFlow()
    
    fun getExpensesByDateRange(startDate: Long, endDate: Long): Flow<List<Expense>> {
        return expenseRepository.getExpensesByDateRange(startDate, endDate)
    }
    
    fun getTotalExpensesByDateRange(startDate: Long, endDate: Long): Flow<Double?> {
        return expenseRepository.getTotalExpensesByDateRange(startDate, endDate)
    }
    
    fun getCategoryTotals(startDate: Long, endDate: Long): Flow<Map<Long, Double>> {
        return expenseRepository.getCategoryTotals(startDate, endDate)
    }
    
    fun insertExpense(expense: Expense, onComplete: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = expenseRepository.insertExpense(expense)
            onComplete(id)
        }
    }
    
    fun updateExpense(expense: Expense, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            expenseRepository.updateExpense(expense)
            onComplete()
        }
    }
    
    fun deleteExpense(expense: Expense, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            expenseRepository.deleteExpense(expense)
            onComplete()
        }
    }
    
    fun selectExpense(expense: Expense?) {
        _selectedExpense.value = expense
    }
    
    suspend fun getExpenseById(id: Long): Expense? {
        return expenseRepository.getExpenseById(id)
    }
}
