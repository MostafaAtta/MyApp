package com.atta.expensetracker.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.atta.expensetracker.data.dao.AccountDao
import com.atta.expensetracker.data.dao.CategoryDao
import com.atta.expensetracker.data.dao.ExpenseDao
import com.atta.expensetracker.data.entity.Account
import com.atta.expensetracker.data.entity.Category
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.AccountType
import com.atta.expensetracker.data.converter.LocalDateTimeConverter

@Database(
    entities = [Expense::class, Category::class, Account::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(LocalDateTimeConverter::class)
abstract class ExpenseTrackerDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao
    abstract fun accountDao(): AccountDao
}