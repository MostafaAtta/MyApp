package com.atta.expensetracker.data.repository

import com.atta.expensetracker.data.dao.AccountDao
import com.atta.expensetracker.data.entity.Account
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccountRepository @Inject constructor(
    private val accountDao: AccountDao
) {
    
    fun getAllAccounts(): Flow<List<Account>> = accountDao.getAllAccounts()
    
    suspend fun getAccountById(id: Long): Account? = accountDao.getAccountById(id)
    
    fun getDefaultAccounts(): Flow<List<Account>> = accountDao.getDefaultAccounts()
    
    suspend fun insertAccount(account: Account): Long = accountDao.insertAccount(account)
    
    suspend fun updateAccount(account: Account) = accountDao.updateAccount(account)
    
    suspend fun deleteAccount(account: Account) = accountDao.deleteAccount(account)
    
    suspend fun deleteAccountById(id: Long) = accountDao.deleteAccountById(id)
    
    suspend fun getAccountCount(): Int = accountDao.getAccountCount()
}
