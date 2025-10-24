package com.atta.expensetracker.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: AccountType,
    val isDefault: Boolean = false
)

enum class AccountType {
    CASH,
    CREDIT_CARD,
    BANK_ACCOUNT,
    OTHER
}