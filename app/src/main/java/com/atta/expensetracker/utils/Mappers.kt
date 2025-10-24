package com.atta.expensetracker.utils

import com.atta.expensetracker.data.entities.*
import com.atta.expensetracker.domain.model.*
import java.util.Date

// Entity to Domain mappings
fun ExpenseEntity.toDomain(category: Category?, account: Account?): Expense? {
    if (category == null || account == null) return null
    return Expense(
        id = id,
        amount = amount,
        description = description,
        category = category,
        account = account,
        date = date,
        source = source.toDomain(),
        status = status.toDomain(),
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun CategoryEntity.toDomain(): Category {
    return Category(
        id = id,
        name = name,
        color = color,
        isDefault = isDefault
    )
}

fun AccountEntity.toDomain(): Account {
    return Account(
        id = id,
        name = name,
        type = type.toDomain(),
        isDefault = isDefault
    )
}

fun com.atta.expensetracker.data.entities.ExpenseSource.toDomain(): com.atta.expensetracker.domain.model.ExpenseSource {
    return when (this) {
        com.atta.expensetracker.data.entities.ExpenseSource.MANUAL -> com.atta.expensetracker.domain.model.ExpenseSource.MANUAL
        com.atta.expensetracker.data.entities.ExpenseSource.VOICE -> com.atta.expensetracker.domain.model.ExpenseSource.VOICE
        com.atta.expensetracker.data.entities.ExpenseSource.SMS -> com.atta.expensetracker.domain.model.ExpenseSource.SMS
    }
}

fun com.atta.expensetracker.data.entities.ExpenseStatus.toDomain(): com.atta.expensetracker.domain.model.ExpenseStatus {
    return when (this) {
        com.atta.expensetracker.data.entities.ExpenseStatus.DRAFT -> com.atta.expensetracker.domain.model.ExpenseStatus.DRAFT
        com.atta.expensetracker.data.entities.ExpenseStatus.CONFIRMED -> com.atta.expensetracker.domain.model.ExpenseStatus.CONFIRMED
    }
}

fun com.atta.expensetracker.data.entities.AccountType.toDomain(): com.atta.expensetracker.domain.model.AccountType {
    return when (this) {
        com.atta.expensetracker.data.entities.AccountType.CASH -> com.atta.expensetracker.domain.model.AccountType.CASH
        com.atta.expensetracker.data.entities.AccountType.CREDIT_CARD -> com.atta.expensetracker.domain.model.AccountType.CREDIT_CARD
        com.atta.expensetracker.data.entities.AccountType.BANK_ACCOUNT -> com.atta.expensetracker.domain.model.AccountType.BANK_ACCOUNT
        com.atta.expensetracker.data.entities.AccountType.OTHER -> com.atta.expensetracker.domain.model.AccountType.OTHER
    }
}

// Domain to Entity mappings
fun Expense.toEntity(): ExpenseEntity {
    return ExpenseEntity(
        id = id,
        amount = amount,
        description = description,
        categoryId = category.id,
        accountId = account.id,
        date = date,
        source = source.toEntity(),
        status = status.toEntity(),
        createdAt = createdAt,
        updatedAt = Date()
    )
}

fun Category.toEntity(): CategoryEntity {
    return CategoryEntity(
        id = id,
        name = name,
        color = color,
        isDefault = isDefault
    )
}

fun Account.toEntity(): AccountEntity {
    return AccountEntity(
        id = id,
        name = name,
        type = type.toEntity(),
        isDefault = isDefault
    )
}

fun com.atta.expensetracker.domain.model.ExpenseSource.toEntity(): com.atta.expensetracker.data.entities.ExpenseSource {
    return when (this) {
        com.atta.expensetracker.domain.model.ExpenseSource.MANUAL -> com.atta.expensetracker.data.entities.ExpenseSource.MANUAL
        com.atta.expensetracker.domain.model.ExpenseSource.VOICE -> com.atta.expensetracker.data.entities.ExpenseSource.VOICE
        com.atta.expensetracker.domain.model.ExpenseSource.SMS -> com.atta.expensetracker.data.entities.ExpenseSource.SMS
    }
}

fun com.atta.expensetracker.domain.model.ExpenseStatus.toEntity(): com.atta.expensetracker.data.entities.ExpenseStatus {
    return when (this) {
        com.atta.expensetracker.domain.model.ExpenseStatus.DRAFT -> com.atta.expensetracker.data.entities.ExpenseStatus.DRAFT
        com.atta.expensetracker.domain.model.ExpenseStatus.CONFIRMED -> com.atta.expensetracker.data.entities.ExpenseStatus.CONFIRMED
    }
}

fun com.atta.expensetracker.domain.model.AccountType.toEntity(): com.atta.expensetracker.data.entities.AccountType {
    return when (this) {
        com.atta.expensetracker.domain.model.AccountType.CASH -> com.atta.expensetracker.data.entities.AccountType.CASH
        com.atta.expensetracker.domain.model.AccountType.CREDIT_CARD -> com.atta.expensetracker.data.entities.AccountType.CREDIT_CARD
        com.atta.expensetracker.domain.model.AccountType.BANK_ACCOUNT -> com.atta.expensetracker.data.entities.AccountType.BANK_ACCOUNT
        com.atta.expensetracker.domain.model.AccountType.OTHER -> com.atta.expensetracker.data.entities.AccountType.OTHER
    }
}