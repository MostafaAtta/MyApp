package com.atta.expensetracker.data.repository

import com.atta.expensetracker.data.dao.ExpenseDao
import com.atta.expensetracker.data.dao.CategoryDao
import com.atta.expensetracker.data.dao.AccountDao
import com.atta.expensetracker.data.entities.ExpenseEntity
import com.atta.expensetracker.domain.model.Expense
import com.atta.expensetracker.domain.model.ExpenseStatus
import com.atta.expensetracker.domain.repository.ExpenseRepository
import com.atta.expensetracker.utils.toEntity
import com.atta.expensetracker.utils.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.Date
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepositoryImpl @Inject constructor(
    private val expenseDao: ExpenseDao,
    private val categoryDao: CategoryDao,
    private val accountDao: AccountDao
) : ExpenseRepository {

    override fun getAllExpenses(): Flow<List<Expense>> {
        return expenseDao.getAllExpenses().map { entities ->
            entities.map { entity ->
                entity.toDomain(
                    category = categoryDao.getCategoryById(entity.categoryId)?.toDomain(),
                    account = accountDao.getAccountById(entity.accountId)?.toDomain()
                )
            }.filterNotNull()
        }
    }

    override fun getExpensesByStatus(status: ExpenseStatus): Flow<List<Expense>> {
        return expenseDao.getExpensesByStatus(status.toEntity()).map { entities ->
            entities.map { entity ->
                entity.toDomain(
                    category = categoryDao.getCategoryById(entity.categoryId)?.toDomain(),
                    account = accountDao.getAccountById(entity.accountId)?.toDomain()
                )
            }.filterNotNull()
        }
    }

    override fun getExpensesByDateRange(startDate: Date, endDate: Date): Flow<List<Expense>> {
        return expenseDao.getExpensesByDateRange(startDate, endDate).map { entities ->
            entities.map { entity ->
                entity.toDomain(
                    category = categoryDao.getCategoryById(entity.categoryId)?.toDomain(),
                    account = accountDao.getAccountById(entity.accountId)?.toDomain()
                )
            }.filterNotNull()
        }
    }

    override fun getExpensesByCategory(categoryId: Long): Flow<List<Expense>> {
        return expenseDao.getExpensesByCategory(categoryId).map { entities ->
            entities.map { entity ->
                entity.toDomain(
                    category = categoryDao.getCategoryById(entity.categoryId)?.toDomain(),
                    account = accountDao.getAccountById(entity.accountId)?.toDomain()
                )
            }.filterNotNull()
        }
    }

    override fun getExpensesByAccount(accountId: Long): Flow<List<Expense>> {
        return expenseDao.getExpensesByAccount(accountId).map { entities ->
            entities.map { entity ->
                entity.toDomain(
                    category = categoryDao.getCategoryById(entity.categoryId)?.toDomain(),
                    account = accountDao.getAccountById(entity.accountId)?.toDomain()
                )
            }.filterNotNull()
        }
    }

    override fun getTotalExpensesByDateRange(startDate: Date, endDate: Date): Flow<Double> {
        return expenseDao.getTotalExpensesByDateRange(startDate, endDate).map { it ?: 0.0 }
    }

    override fun getCategoryExpensesByDateRange(startDate: Date, endDate: Date): Flow<Map<Long, Double>> {
        return expenseDao.getCategoryExpensesByDateRange(startDate, endDate).map { sums ->
            sums.associate { it.categoryId to it.total }
        }
    }

    override suspend fun getExpenseById(id: Long): Expense? {
        val entity = expenseDao.getExpenseById(id) ?: return null
        val category = categoryDao.getCategoryById(entity.categoryId)?.toDomain() ?: return null
        val account = accountDao.getAccountById(entity.accountId)?.toDomain() ?: return null
        return entity.toDomain(category, account)
    }

    override suspend fun insertExpense(expense: Expense): Long {
        return expenseDao.insertExpense(expense.toEntity())
    }

    override suspend fun updateExpense(expense: Expense) {
        expenseDao.updateExpense(expense.toEntity())
    }

    override suspend fun deleteExpense(expense: Expense) {
        expenseDao.deleteExpense(expense.toEntity())
    }

    override suspend fun deleteExpenseById(id: Long) {
        expenseDao.deleteExpenseById(id)
    }
}