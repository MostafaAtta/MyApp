package com.atta.expensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseSource
import com.atta.expensetracker.data.entity.ExpenseStatus
import com.atta.expensetracker.data.repository.ExpenseRepository
import com.atta.expensetracker.data.repository.CategoryRepository
import com.atta.expensetracker.data.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class AddExpenseViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    private val categoryRepository: CategoryRepository,
    private val accountRepository: AccountRepository
) : ViewModel() {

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

    private val _uiState = MutableStateFlow(AddExpenseUiState())
    val uiState = _uiState.asStateFlow()

    fun updateAmount(amount: String) {
        _uiState.value = _uiState.value.copy(amount = amount)
    }

    fun updateCategory(category: String) {
        _uiState.value = _uiState.value.copy(category = category)
    }

    fun updateAccount(account: String) {
        _uiState.value = _uiState.value.copy(account = account)
    }

    fun updateDescription(description: String) {
        _uiState.value = _uiState.value.copy(description = description)
    }

    fun updateMerchant(merchant: String) {
        _uiState.value = _uiState.value.copy(merchant = merchant)
    }

    fun updateDate(date: LocalDateTime) {
        _uiState.value = _uiState.value.copy(date = date)
    }

    fun setSource(source: ExpenseSource) {
        _uiState.value = _uiState.value.copy(source = source)
    }

    fun setStatus(status: ExpenseStatus) {
        _uiState.value = _uiState.value.copy(status = status)
    }

    fun clearForm() {
        _uiState.value = AddExpenseUiState()
    }

    fun saveExpense() {
        val currentState = _uiState.value
        if (isValidExpense(currentState)) {
            viewModelScope.launch {
                try {
                    val expense = Expense(
                        amount = currentState.amount.toDouble(),
                        category = currentState.category,
                        account = currentState.account,
                        date = currentState.date,
                        description = currentState.description,
                        source = currentState.source,
                        status = currentState.status,
                        merchant = currentState.merchant.takeIf { it.isNotBlank() }
                    )
                    expenseRepository.insertExpense(expense)
                    clearForm()
                } catch (e: Exception) {
                    _uiState.value = currentState.copy(error = e.message ?: "Failed to save expense")
                }
            }
        } else {
            _uiState.value = currentState.copy(error = "Please fill in all required fields")
        }
    }

    private fun isValidExpense(state: AddExpenseUiState): Boolean {
        return state.amount.isNotBlank() && 
               state.category.isNotBlank() && 
               state.account.isNotBlank() &&
               state.description.isNotBlank()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class AddExpenseUiState(
    val amount: String = "",
    val category: String = "",
    val account: String = "",
    val description: String = "",
    val merchant: String = "",
    val date: LocalDateTime = LocalDateTime.now(),
    val source: ExpenseSource = ExpenseSource.MANUAL,
    val status: ExpenseStatus = ExpenseStatus.CONFIRMED,
    val error: String? = null
)