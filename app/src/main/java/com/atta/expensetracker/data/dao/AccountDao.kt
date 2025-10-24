package com.atta.expensetracker.data.dao

import androidx.room.*
import com.atta.expensetracker.data.entity.Account
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {
    @Query("SELECT * FROM accounts ORDER BY name ASC")
    fun getAllAccounts(): Flow<List<Account>>

    @Query("SELECT * FROM accounts WHERE isDefault = 1")
    suspend fun getDefaultAccounts(): List<Account>

    @Insert
    suspend fun insertAccount(account: Account): Long

    @Update
    suspend fun updateAccount(account: Account)

    @Delete
    suspend fun deleteAccount(account: Account)

    @Query("DELETE FROM accounts WHERE id = :id AND isDefault = 0")
    suspend fun deleteAccountById(id: Long)
}