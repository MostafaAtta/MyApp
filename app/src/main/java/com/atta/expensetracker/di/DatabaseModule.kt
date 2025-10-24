package com.atta.expensetracker.di

import android.content.Context
import androidx.room.Room
import com.atta.expensetracker.data.dao.AccountDao
import com.atta.expensetracker.data.dao.CategoryDao
import com.atta.expensetracker.data.dao.ExpenseDao
import com.atta.expensetracker.data.database.ExpenseTrackerDatabase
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
    fun provideExpenseTrackerDatabase(@ApplicationContext context: Context): ExpenseTrackerDatabase {
        return Room.databaseBuilder(
            context,
            ExpenseTrackerDatabase::class.java,
            "expense_tracker_database"
        ).build()
    }

    @Provides
    fun provideExpenseDao(database: ExpenseTrackerDatabase): ExpenseDao = database.expenseDao()

    @Provides
    fun provideCategoryDao(database: ExpenseTrackerDatabase): CategoryDao = database.categoryDao()

    @Provides
    fun provideAccountDao(database: ExpenseTrackerDatabase): AccountDao = database.accountDao()
}