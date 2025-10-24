package com.atta.myapp.di

import android.content.Context
import com.atta.myapp.data.AppDatabase
import com.atta.myapp.data.dao.AccountDao
import com.atta.myapp.data.dao.CategoryDao
import com.atta.myapp.data.dao.ExpenseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDb(@ApplicationContext context: Context): AppDatabase = AppDatabase.build(context)

    @Provides fun provideExpenseDao(db: AppDatabase): ExpenseDao = db.expenseDao()
    @Provides fun provideCategoryDao(db: AppDatabase): CategoryDao = db.categoryDao()
    @Provides fun provideAccountDao(db: AppDatabase): AccountDao = db.accountDao()
}
