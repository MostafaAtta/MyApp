package com.atta.expensetracker.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.atta.expensetracker.ui.components.ExpenseCard
import com.atta.expensetracker.ui.components.MonthlyChart
import com.atta.expensetracker.ui.components.QuickStatsCard
import com.atta.expensetracker.ui.viewmodel.DashboardViewModel
import java.time.YearMonth
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val monthlyExpenses by viewModel.monthlyExpenses.collectAsState()
    val totalMonthlyExpenses by viewModel.totalMonthlyExpenses.collectAsState()
    val categoryBreakdown by viewModel.categoryBreakdown.collectAsState()
    val draftExpenses by viewModel.draftExpenses.collectAsState()
    val selectedMonth by viewModel.selectedMonth.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expense Tracker") },
                actions = {
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("add_expense") }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Expense")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Month selector
            item {
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = selectedMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Button(
                                onClick = { 
                                    viewModel.changeMonth(selectedMonth.minusMonths(1))
                                }
                            ) {
                                Icon(Icons.Default.ChevronLeft, contentDescription = "Previous Month")
                            }
                            Button(
                                onClick = { 
                                    viewModel.changeMonth(selectedMonth.plusMonths(1))
                                }
                            ) {
                                Icon(Icons.Default.ChevronRight, contentDescription = "Next Month")
                            }
                        }
                    }
                }
            }

            // Quick stats
            item {
                QuickStatsCard(
                    totalExpenses = totalMonthlyExpenses,
                    draftCount = draftExpenses.size
                )
            }

            // Chart
            item {
                Card {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Monthly Breakdown",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        MonthlyChart(categoryBreakdown = categoryBreakdown)
                    }
                }
            }

            // Recent expenses
            item {
                Text(
                    text = "Recent Expenses",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            items(monthlyExpenses.take(10)) { expense ->
                ExpenseCard(
                    expense = expense,
                    onEdit = { /* TODO: Navigate to edit screen */ },
                    onDelete = { /* TODO: Show delete confirmation */ }
                )
            }

            // Draft expenses section
            if (draftExpenses.isNotEmpty()) {
                item {
                    Text(
                        text = "Draft Expenses (${draftExpenses.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                items(draftExpenses) { expense ->
                    ExpenseCard(
                        expense = expense,
                        onEdit = { /* TODO: Navigate to edit screen */ },
                        onDelete = { viewModel.deleteDraftExpense(expense) },
                        onConfirm = { viewModel.confirmDraftExpense(expense) },
                        isDraft = true
                    )
                }
            }
        }
    }
}