package com.atta.expensetracker.domain.repository

import com.atta.expensetracker.domain.model.Account
import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    
    fun getAllAccounts(): Flow<List<Account>>
    
    fun getDefaultAccounts(): Flow<List<Account>>
    
    suspend fun getAccountById(id: Long): Account?
    
    suspend fun getAccountByName(name: String): Account?
    
    suspend fun insertAccount(account: Account): Long
    
    suspend fun updateAccount(account: Account)
    
    suspend fun deleteAccount(account: Account)
    
    suspend fun deleteAccountById(id: Long)
    
    suspend fun initializeDefaultAccounts()
}