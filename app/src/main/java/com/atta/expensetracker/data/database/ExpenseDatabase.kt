package com.atta.expensetracker.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.atta.expensetracker.data.dao.AccountDao
import com.atta.expensetracker.data.dao.CategoryDao
import com.atta.expensetracker.data.dao.ExpenseDao
import com.atta.expensetracker.data.entity.Account
import com.atta.expensetracker.data.entity.Category
import com.atta.expensetracker.data.entity.Expense
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Category::class, Account::class, Expense::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class ExpenseDatabase : RoomDatabase() {
    
    abstract fun categoryDao(): CategoryDao
    abstract fun accountDao(): AccountDao
    abstract fun expenseDao(): ExpenseDao
    
    companion object {
        @Volatile
        private var INSTANCE: ExpenseDatabase? = null
        
        fun getDatabase(context: Context): ExpenseDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ExpenseDatabase::class.java,
                    "expense_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
        
        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database.categoryDao(), database.accountDao())
                    }
                }
            }
        }
        
        private suspend fun populateDatabase(categoryDao: CategoryDao, accountDao: AccountDao) {
            // Insert default categories
            val defaultCategories = listOf(
                Category(name = "Groceries", icon = "🛒", color = "#4CAF50", isDefault = true),
                Category(name = "Transport", icon = "🚗", color = "#2196F3", isDefault = true),
                Category(name = "Food & Drinks", icon = "🍔", color = "#FF9800", isDefault = true),
                Category(name = "Rent & Bills", icon = "🏠", color = "#F44336", isDefault = true),
                Category(name = "Entertainment", icon = "🎬", color = "#9C27B0", isDefault = true),
                Category(name = "Health", icon = "💊", color = "#00BCD4", isDefault = true),
                Category(name = "Shopping", icon = "🛍️", color = "#E91E63", isDefault = true),
                Category(name = "Others", icon = "📂", color = "#607D8B", isDefault = true)
            )
            categoryDao.insertCategories(defaultCategories)
            
            // Insert default accounts
            val defaultAccounts = listOf(
                Account(name = "Cash", type = "Cash", icon = "💵", color = "#4CAF50", isDefault = true),
                Account(name = "Credit Card", type = "Credit Card", icon = "💳", color = "#2196F3", isDefault = true),
                Account(name = "Bank Account", type = "Bank Account", icon = "🏦", color = "#FF9800", isDefault = true)
            )
            accountDao.insertAccounts(defaultAccounts)
        }
    }
}
