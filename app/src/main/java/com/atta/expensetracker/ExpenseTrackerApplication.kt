package com.atta.expensetracker

import android.app.Application
import com.atta.expensetracker.di.ApplicationScope
import com.atta.expensetracker.domain.repository.AccountRepository
import com.atta.expensetracker.domain.repository.CategoryRepository
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class ExpenseTrackerApplication : Application() {

    @Inject
    lateinit var categoryRepository: CategoryRepository

    @Inject
    lateinit var accountRepository: AccountRepository

    @Inject
    @ApplicationScope
    lateinit var applicationScope: CoroutineScope

    override fun onCreate() {
        super.onCreate()
        
        // Initialize default categories and accounts
        applicationScope.launch {
            categoryRepository.initializeDefaultCategories()
            accountRepository.initializeDefaultAccounts()
        }
    }
}