package com.atta.myapp.di

import com.atta.myapp.data.dao.AccountDao
import com.atta.myapp.data.dao.CategoryDao
import com.atta.myapp.data.dao.ExpenseDao
import com.atta.myapp.data.repository.AccountRepository
import com.atta.myapp.data.repository.CategoryRepository
import com.atta.myapp.data.repository.ExpenseRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides fun provideExpenseRepository(dao: ExpenseDao) = ExpenseRepository(dao)
    @Provides fun provideCategoryRepository(dao: CategoryDao) = CategoryRepository(dao)
    @Provides fun provideAccountRepository(dao: AccountDao) = AccountRepository(dao)
}
