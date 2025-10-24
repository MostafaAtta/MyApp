package com.atta.expensetracker.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.Date

@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = AccountEntity::class,
            parentColumns = ["id"],
            childColumns = ["accountId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val description: String,
    val categoryId: Long,
    val accountId: Long,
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