package com.atta.expensetracker.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Account::class,
            parentColumns = ["id"],
            childColumns = ["accountId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("categoryId"), Index("accountId"), Index("date")]
)
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val categoryId: Long?,
    val accountId: Long?,
    val description: String = "",
    val merchant: String = "",
    val date: Long = System.currentTimeMillis(),
    val source: ExpenseSource = ExpenseSource.MANUAL,
    val status: ExpenseStatus = ExpenseStatus.CONFIRMED,
    val rawSmsText: String? = null, // For SMS-based expenses
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class ExpenseSource {
    MANUAL,
    VOICE,
    SMS
}

enum class ExpenseStatus {
    DRAFT,      // SMS-detected, needs confirmation
    CONFIRMED   // User confirmed or manually added
}
