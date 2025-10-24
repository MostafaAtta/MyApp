package com.atta.expensetracker.domain.model

data class Account(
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