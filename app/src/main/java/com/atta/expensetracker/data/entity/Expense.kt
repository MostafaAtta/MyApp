package com.atta.expensetracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val category: String,
    val account: String,
    val date: LocalDateTime,
    val description: String,
    val source: ExpenseSource,
    val status: ExpenseStatus,
    val merchant: String? = null
)

enum class ExpenseSource {
    VOICE,
    MANUAL,
    SMS
}

enum class ExpenseStatus {
    DRAFT,
    CONFIRMED
}