package com.atta.expensetracker.data.database

import androidx.room.TypeConverter
import com.atta.expensetracker.data.entities.AccountType
import com.atta.expensetracker.data.entities.ExpenseSource
import com.atta.expensetracker.data.entities.ExpenseStatus
import java.util.Date

class Converters {
    
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    @TypeConverter
    fun fromExpenseSource(source: ExpenseSource): String {
        return source.name
    }

    @TypeConverter
    fun toExpenseSource(source: String): ExpenseSource {
        return ExpenseSource.valueOf(source)
    }

    @TypeConverter
    fun fromExpenseStatus(status: ExpenseStatus): String {
        return status.name
    }

    @TypeConverter
    fun toExpenseStatus(status: String): ExpenseStatus {
        return ExpenseStatus.valueOf(status)
    }

    @TypeConverter
    fun fromAccountType(type: AccountType): String {
        return type.name
    }

    @TypeConverter
    fun toAccountType(type: String): AccountType {
        return AccountType.valueOf(type)
    }
}