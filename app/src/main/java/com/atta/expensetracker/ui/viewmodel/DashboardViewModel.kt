package com.atta.expensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.repository.ExpenseRepository
import com.atta.expensetracker.data.repository.CategoryRepository
import com.atta.expensetracker.data.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.YearMonth
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    private val categoryRepository: CategoryRepository,
    private val accountRepository: AccountRepository
) : ViewModel() {

    private val _selectedMonth = MutableStateFlow(YearMonth.now())
    val selectedMonth = _selectedMonth.asStateFlow()

    val allExpenses = expenseRepository.getAllExpenses()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val categories = categoryRepository.getAllCategories()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val accounts = accountRepository.getAllAccounts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val monthlyExpenses = combine(
        allExpenses,
        selectedMonth
    ) { expenses, month ->
        val startOfMonth = month.atDay(1).atStartOfDay()
        val endOfMonth = month.atEndOfMonth().atTime(23, 59, 59)
        expenses.filter { expense ->
            expense.date.isAfter(startOfMonth.minusNanos(1)) && 
            expense.date.isBefore(endOfMonth.plusNanos(1)) &&
            expense.status == com.atta.expensetracker.data.entity.ExpenseStatus.CONFIRMED
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val totalMonthlyExpenses = monthlyExpenses.map { expenses ->
        expenses.sumOf { it.amount }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0.0
    )

    val categoryBreakdown = monthlyExpenses.map { expenses ->
        expenses.groupBy { it.category }
            .mapValues { (_, expenses) -> expenses.sumOf { it.amount } }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyMap()
    )

    val draftExpenses = expenseRepository.getExpensesByStatus(
        com.atta.expensetracker.data.entity.ExpenseStatus.DRAFT
    ).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun changeMonth(month: YearMonth) {
        _selectedMonth.value = month
    }

    fun confirmDraftExpense(expense: Expense) {
        viewModelScope.launch {
            expenseRepository.updateExpense(
                expense.copy(status = com.atta.expensetracker.data.entity.ExpenseStatus.CONFIRMED)
            )
        }
    }

    fun deleteDraftExpense(expense: Expense) {
        viewModelScope.launch {
            expenseRepository.deleteExpense(expense)
        }
    }
}