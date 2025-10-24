package com.atta.myapp.data.repository

import com.atta.myapp.data.dao.AccountDao
import com.atta.myapp.data.entity.AccountEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AccountRepository @Inject constructor(
    private val accountDao: AccountDao
) {
    fun observeAll(): Flow<List<AccountEntity>> = accountDao.observeAll()

    suspend fun getAll(): List<AccountEntity> = accountDao.getAll()

    suspend fun upsert(name: String): Long = accountDao.upsert(AccountEntity(name = name))

    suspend fun delete(account: AccountEntity) = accountDao.delete(account)
}
