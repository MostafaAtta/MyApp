package com.atta.expensetracker.domain.model

data class Category(
    val id: Long = 0,
    val name: String,
    val color: String = "#FF6B35",
    val isDefault: Boolean = false
)