package com.atta.myapp.data.repository

import com.atta.myapp.data.dao.ExpenseDao
import com.atta.myapp.data.entity.ExpenseEntity
import com.atta.myapp.data.model.ExpenseSource
import com.atta.myapp.data.model.ExpenseStatus
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ExpenseRepository @Inject constructor(
    private val expenseDao: ExpenseDao
) {
    fun observeByMonth(monthStart: Long, monthEnd: Long): Flow<List<ExpenseEntity>> =
        expenseDao.observeByDateRange(monthStart, monthEnd)

    fun observeDrafts(): Flow<List<ExpenseEntity>> = expenseDao.observeByStatus(ExpenseStatus.DRAFT)

    fun observeMonthlyTotal(monthStart: Long, monthEnd: Long): Flow<Double?> =
        expenseDao.observeTotalConfirmedInRange(monthStart, monthEnd)

    fun observeCategoryTotals(monthStart: Long, monthEnd: Long): Flow<List<ExpenseDao.CategoryTotal>> =
        expenseDao.observeCategoryTotals(monthStart, monthEnd)

    suspend fun addConfirmed(
        amount: Double,
        categoryId: Long?,
        accountId: Long?,
        date: Long,
        description: String?,
        merchant: String?,
        source: ExpenseSource
    ): Long = expenseDao.insert(
        ExpenseEntity(
            amount = amount,
            categoryId = categoryId,
            accountId = accountId,
            date = date,
            description = description,
            merchant = merchant,
            source = source,
            status = ExpenseStatus.CONFIRMED
        )
    )

    suspend fun addDraftFromSms(
        amount: Double,
        merchant: String?,
        date: Long
    ): Long = expenseDao.insert(
        ExpenseEntity(
            amount = amount,
            categoryId = null,
            accountId = null,
            date = date,
            description = null,
            merchant = merchant,
            source = ExpenseSource.SMS,
            status = ExpenseStatus.DRAFT
        )
    )

    suspend fun confirm(expense: ExpenseEntity, categoryId: Long?, accountId: Long?, description: String?): Unit =
        expenseDao.update(
            expense.copy(
                categoryId = categoryId,
                accountId = accountId,
                description = description,
                status = ExpenseStatus.CONFIRMED
            )
        )

    suspend fun update(expense: ExpenseEntity) = expenseDao.update(expense)
    suspend fun delete(expense: ExpenseEntity) = expenseDao.delete(expense)
}
