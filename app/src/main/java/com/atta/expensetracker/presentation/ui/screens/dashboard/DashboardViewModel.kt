package com.atta.expensetracker.presentation.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.atta.expensetracker.domain.model.Expense
import com.atta.expensetracker.domain.repository.CategoryRepository
import com.atta.expensetracker.domain.usecase.GetExpensesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getExpensesUseCase: GetExpensesUseCase,
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // Load monthly total
                getExpensesUseCase.getCurrentMonthTotal()
                    .collect { total ->
                        _uiState.value = _uiState.value.copy(
                            monthlyTotal = total,
                            isLoading = false
                        )
                    }
                
                // Load category breakdown
                combine(
                    getExpensesUseCase.getCurrentMonthCategoryBreakdown(),
                    categoryRepository.getAllCategories()
                ) { breakdown, categories ->
                    val categoryMap = categories.associateBy { it.id }
                    breakdown.mapKeys { (categoryId, _) ->
                        categoryMap[categoryId]?.name ?: "Unknown"
                    }
                }.collect { categoryBreakdown ->
                    _uiState.value = _uiState.value.copy(
                        categoryBreakdown = categoryBreakdown
                    )
                }
                
                // Load recent expenses
                getExpensesUseCase.getCurrentMonthExpenses()
                    .collect { expenses ->
                        _uiState.value = _uiState.value.copy(
                            recentExpenses = expenses.take(5)
                        )
                    }
                    
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    fun onAddExpenseClick() {
        // TODO: Navigate to add expense screen
    }

    fun refresh() {
        loadDashboardData()
    }
}

data class DashboardUiState(
    val monthlyTotal: Double = 0.0,
    val categoryBreakdown: Map<String, Double> = emptyMap(),
    val recentExpenses: List<Expense> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)