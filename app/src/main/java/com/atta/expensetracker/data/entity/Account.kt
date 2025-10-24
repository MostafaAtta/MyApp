package com.atta.expensetracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class Account(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: String, // Cash, Credit Card, Bank Account
    val icon: String = "💳", // Emoji icon
    val color: String = "#03DAC5",
    val isDefault: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
