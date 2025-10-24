package com.atta.expensetracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val icon: String = "📂", // Emoji icon
    val color: String = "#6200EE", // Hex color
    val isDefault: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
