package com.atta.myapp.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.myapp.data.entity.ExpenseEntity
import com.atta.myapp.data.dao.ExpenseDao
import com.atta.myapp.data.model.ExpenseSource
import com.atta.myapp.data.model.ExpenseStatus
import com.atta.myapp.data.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.Calendar

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val repo: ExpenseRepository
) : ViewModel() {
    private fun monthBounds(millis: Long): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        cal.timeInMillis = millis
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        cal.add(Calendar.MONTH, 1)
        cal.add(Calendar.MILLISECOND, -1)
        val end = cal.timeInMillis
        return start to end
    }

    private val now = System.currentTimeMillis()
    private val bounds = monthBounds(now)

    val monthlyExpenses: StateFlow<List<ExpenseEntity>> =
        repo.observeByMonth(bounds.first, bounds.second)
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val monthlyTotal: StateFlow<Double> =
        repo.observeMonthlyTotal(bounds.first, bounds.second)
            .map { it ?: 0.0 }
            .stateIn(viewModelScope, SharingStarted.Lazily, 0.0)

    val categoryTotals: StateFlow<List<ExpenseDao.CategoryTotal>> =
        repo.observeCategoryTotals(bounds.first, bounds.second)
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    suspend fun addConfirmed(amount: Double, categoryId: Long?, accountId: Long?, date: Long, description: String?, merchant: String?, source: ExpenseSource) =
        repo.addConfirmed(amount, categoryId, accountId, date, description, merchant, source)

    val drafts: StateFlow<List<ExpenseEntity>> =
        repo.observeDrafts().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    suspend fun confirmDraft(expense: ExpenseEntity, categoryId: Long?, accountId: Long?, description: String?) =
        repo.confirm(expense, categoryId, accountId, description)
}
