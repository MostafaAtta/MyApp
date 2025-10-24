package com.atta.myapp.di

import com.atta.myapp.data.dao.AccountDao
import com.atta.myapp.data.dao.CategoryDao
import com.atta.myapp.data.entity.AccountEntity
import com.atta.myapp.data.entity.CategoryEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SeedModule {
    @Provides
    @Singleton
    fun seedDefaults(categoryDao: CategoryDao, accountDao: AccountDao): Any {
        CoroutineScope(Dispatchers.IO).launch {
            if (categoryDao.count() == 0) {
                listOf(
                    "Groceries",
                    "Transport",
                    "Food & Drinks",
                    "Rent & Bills",
                    "Entertainment",
                    "Health",
                    "Others"
                ).forEach { categoryDao.upsert(CategoryEntity(name = it)) }
            }
            if (accountDao.count() == 0) {
                listOf("Cash", "Credit Card", "Bank Account")
                    .forEach { accountDao.upsert(AccountEntity(name = it)) }
            }
        }
        return Any()
    }
}
