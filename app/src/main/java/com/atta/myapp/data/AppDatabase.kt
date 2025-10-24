package com.atta.myapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.atta.myapp.data.dao.AccountDao
import com.atta.myapp.data.dao.CategoryDao
import com.atta.myapp.data.dao.ExpenseDao
import com.atta.myapp.data.entity.AccountEntity
import com.atta.myapp.data.entity.CategoryEntity
import com.atta.myapp.data.entity.ExpenseEntity
import com.atta.myapp.data.model.ExpenseSource
import com.atta.myapp.data.model.ExpenseStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class Converters {
    @TypeConverter
    fun fromSource(value: ExpenseSource): String = value.name

    @TypeConverter
    fun toSource(value: String): ExpenseSource = ExpenseSource.valueOf(value)

    @TypeConverter
    fun fromStatus(value: ExpenseStatus): String = value.name

    @TypeConverter
    fun toStatus(value: String): ExpenseStatus = ExpenseStatus.valueOf(value)
}

@Database(
    entities = [ExpenseEntity::class, CategoryEntity::class, AccountEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao
    abstract fun accountDao(): AccountDao

    companion object {
        fun build(context: Context): AppDatabase = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "expense_tracker.db"
        ).addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
            }
        }).fallbackToDestructiveMigration().build()
    }
}
