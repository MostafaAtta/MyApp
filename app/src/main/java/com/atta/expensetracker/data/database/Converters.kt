package com.atta.expensetracker.data.database

import androidx.room.TypeConverter
import com.atta.expensetracker.data.entity.ExpenseSource
import com.atta.expensetracker.data.entity.ExpenseStatus

class Converters {
    
    @TypeConverter
    fun fromExpenseSource(source: ExpenseSource): String {
        return source.name
    }
    
    @TypeConverter
    fun toExpenseSource(value: String): ExpenseSource {
        return ExpenseSource.valueOf(value)
    }
    
    @TypeConverter
    fun fromExpenseStatus(status: ExpenseStatus): String {
        return status.name
    }
    
    @TypeConverter
    fun toExpenseStatus(value: String): ExpenseStatus {
        return ExpenseStatus.valueOf(value)
    }
}
