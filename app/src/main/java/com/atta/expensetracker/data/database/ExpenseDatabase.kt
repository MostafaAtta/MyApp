package com.atta.expensetracker.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.atta.expensetracker.data.dao.AccountDao
import com.atta.expensetracker.data.dao.CategoryDao
import com.atta.expensetracker.data.dao.ExpenseDao
import com.atta.expensetracker.data.entities.AccountEntity
import com.atta.expensetracker.data.entities.AccountType
import com.atta.expensetracker.data.entities.CategoryEntity
import com.atta.expensetracker.data.entities.ExpenseEntity
import kotlinx.coroutines.CoroutineScope

@Database(
    entities = [
        ExpenseEntity::class,
        CategoryEntity::class,
        AccountEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class ExpenseDatabase : RoomDatabase() {
    
    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao
    abstract fun accountDao(): AccountDao
    
    companion object {
        const val DATABASE_NAME = "expense_tracker_database"
        
        fun buildDatabase(
            context: android.content.Context,
            scope: CoroutineScope
        ): ExpenseDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                ExpenseDatabase::class.java,
                DATABASE_NAME
            )
                .addCallback(DatabaseCallback(scope))
                .build()
        }
    }
    
    private class DatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            // Pre-populate database with default categories and accounts
        }
    }
}