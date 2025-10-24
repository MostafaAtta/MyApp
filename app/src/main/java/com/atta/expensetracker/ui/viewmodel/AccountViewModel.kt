package com.atta.expensetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.data.entity.Account
import com.atta.expensetracker.data.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AccountViewModel @Inject constructor(
    private val accountRepository: AccountRepository
) : ViewModel() {
    
    val allAccounts: StateFlow<List<Account>> = accountRepository.getAllAccounts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    
    fun insertAccount(account: Account, onComplete: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = accountRepository.insertAccount(account)
            onComplete(id)
        }
    }
    
    fun updateAccount(account: Account, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            accountRepository.updateAccount(account)
            onComplete()
        }
    }
    
    fun deleteAccount(account: Account, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            accountRepository.deleteAccount(account)
            onComplete()
        }
    }
    
    suspend fun getAccountById(id: Long): Account? {
        return accountRepository.getAccountById(id)
    }
}
