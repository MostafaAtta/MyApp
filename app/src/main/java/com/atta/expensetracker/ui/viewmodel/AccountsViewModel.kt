package com.atta.expensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.data.entity.Account
import com.atta.expensetracker.data.entity.AccountType
import com.atta.expensetracker.data.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountsViewModel @Inject constructor(
    private val accountRepository: AccountRepository
) : ViewModel() {

    val accounts = accountRepository.getAllAccounts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        // Initialize default accounts if none exist
        viewModelScope.launch {
            val existingAccounts = accountRepository.getDefaultAccounts()
            if (existingAccounts.isEmpty()) {
                initializeDefaultAccounts()
            }
        }
    }

    private suspend fun initializeDefaultAccounts() {
        val defaultAccounts = listOf(
            Account(name = "Cash", type = AccountType.CASH, isDefault = true),
            Account(name = "Credit Card", type = AccountType.CREDIT_CARD, isDefault = true),
            Account(name = "Bank Account", type = AccountType.BANK_ACCOUNT, isDefault = true)
        )
        
        defaultAccounts.forEach { account ->
            accountRepository.insertAccount(account)
        }
    }

    fun addAccount(account: Account) {
        viewModelScope.launch {
            accountRepository.insertAccount(account)
        }
    }

    fun updateAccount(account: Account) {
        viewModelScope.launch {
            accountRepository.updateAccount(account)
        }
    }

    fun deleteAccount(account: Account) {
        viewModelScope.launch {
            accountRepository.deleteAccount(account)
        }
    }
}