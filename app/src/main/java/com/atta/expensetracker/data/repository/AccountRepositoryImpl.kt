package com.atta.expensetracker.data.repository

import com.atta.expensetracker.data.dao.AccountDao
import com.atta.expensetracker.data.entities.AccountEntity
import com.atta.expensetracker.data.entities.AccountType
import com.atta.expensetracker.domain.model.Account
import com.atta.expensetracker.domain.repository.AccountRepository
import com.atta.expensetracker.utils.toDomain
import com.atta.expensetracker.utils.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccountRepositoryImpl @Inject constructor(
    private val accountDao: AccountDao
) : AccountRepository {

    override fun getAllAccounts(): Flow<List<Account>> {
        return accountDao.getAllAccounts().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getDefaultAccounts(): Flow<List<Account>> {
        return accountDao.getDefaultAccounts().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getAccountById(id: Long): Account? {
        return accountDao.getAccountById(id)?.toDomain()
    }

    override suspend fun getAccountByName(name: String): Account? {
        return accountDao.getAccountByName(name)?.toDomain()
    }

    override suspend fun insertAccount(account: Account): Long {
        return accountDao.insertAccount(account.toEntity())
    }

    override suspend fun updateAccount(account: Account) {
        accountDao.updateAccount(account.toEntity())
    }

    override suspend fun deleteAccount(account: Account) {
        accountDao.deleteAccount(account.toEntity())
    }

    override suspend fun deleteAccountById(id: Long) {
        accountDao.deleteAccountById(id)
    }

    override suspend fun initializeDefaultAccounts() {
        val defaultAccounts = listOf(
            AccountEntity(name = "Cash", type = AccountType.CASH, isDefault = true),
            AccountEntity(name = "Credit Card", type = AccountType.CREDIT_CARD, isDefault = true),
            AccountEntity(name = "Bank Account", type = AccountType.BANK_ACCOUNT, isDefault = true)
        )

        defaultAccounts.forEach { account ->
            if (accountDao.getAccountByName(account.name) == null) {
                accountDao.insertAccount(account)
            }
        }
    }
}