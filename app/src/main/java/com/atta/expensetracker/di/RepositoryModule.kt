package com.atta.expensetracker.di

import com.atta.expensetracker.data.repository.AccountRepositoryImpl
import com.atta.expensetracker.data.repository.CategoryRepositoryImpl
import com.atta.expensetracker.data.repository.ExpenseRepositoryImpl
import com.atta.expensetracker.domain.repository.AccountRepository
import com.atta.expensetracker.domain.repository.CategoryRepository
import com.atta.expensetracker.domain.repository.ExpenseRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindExpenseRepository(
        expenseRepositoryImpl: ExpenseRepositoryImpl
    ): ExpenseRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        categoryRepositoryImpl: CategoryRepositoryImpl
    ): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindAccountRepository(
        accountRepositoryImpl: AccountRepositoryImpl
    ): AccountRepository
}