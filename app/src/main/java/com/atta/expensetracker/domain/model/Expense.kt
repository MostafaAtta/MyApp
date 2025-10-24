package com.atta.expensetracker.domain.model

import java.util.Date

data class Expense(
    val id: Long = 0,
    val amount: Double,
    val description: String,
    val category: Category,
    val account: Account,
    val date: Date,
    val source: ExpenseSource,
    val status: ExpenseStatus,
    val createdAt: Date = Date(),
    val updatedAt: Date = Date()
)

enum class ExpenseSource {
    MANUAL,
    VOICE,
    SMS
}

enum class ExpenseStatus {
    DRAFT,
    CONFIRMED
}