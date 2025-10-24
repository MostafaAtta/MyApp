package com.atta.expensetracker.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.ui.viewmodel.CategoryViewModel
import com.atta.expensetracker.ui.viewmodel.ExpenseViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DraftsScreen(
    onNavigateBack: () -> Unit,
    onEditExpense: (Long) -> Unit,
    expenseViewModel: ExpenseViewModel = hiltViewModel(),
    categoryViewModel: CategoryViewModel = hiltViewModel()
) {
    val draftExpenses by expenseViewModel.draftExpenses.collectAsState()
    val categories by categoryViewModel.allCategories.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Draft Expenses") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (draftExpenses.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Message,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "No draft expenses",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "SMS-detected transactions will appear here",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "${draftExpenses.size} pending ${if (draftExpenses.size == 1) "transaction" else "transactions"}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                items(draftExpenses) { expense ->
                    DraftExpenseCard(
                        expense = expense,
                        categoryName = categories.find { it.id == expense.categoryId }?.name,
                        categoryIcon = categories.find { it.id == expense.categoryId }?.icon,
                        onClick = { onEditExpense(expense.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun DraftExpenseCard(
    expense: Expense,
    categoryName: String?,
    categoryIcon: String?,
    onClick: () -> Unit
) {
    val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (categoryIcon != null) {
                        Text(
                            text = categoryIcon,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Message,
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    
                    Column {
                        Text(
                            text = "£${String.format("%.2f", expense.amount)}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        if (categoryName != null) {
                            Text(
                                text = categoryName,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
                
                Chip(
                    onClick = { },
                    label = { Text("Review") },
                    colors = ChipDefaults.chipColors(
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        labelColor = MaterialTheme.colorScheme.onTertiary
                    )
                )
            }
            
            if (expense.merchant.isNotEmpty()) {
                Text(
                    text = "Merchant: ${expense.merchant}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
            }
            
            if (expense.description.isNotEmpty()) {
                Text(
                    text = expense.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                )
            }
            
            Text(
                text = dateFormat.format(Date(expense.date)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.5f)
            )
            
            if (expense.rawSmsText != null) {
                Divider(modifier = Modifier.padding(vertical = 4.dp))
                Text(
                    text = "SMS: ${expense.rawSmsText}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.6f),
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
private fun Chip(
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    colors: androidx.compose.material3.ChipColors = ChipDefaults.chipColors()
) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.small,
        color = colors.containerColor,
        modifier = Modifier.padding(horizontal = 4.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            ProvideTextStyle(MaterialTheme.typography.labelMedium) {
                label()
            }
        }
    }
}

object ChipDefaults {
    @Composable
    fun chipColors(
        containerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.secondaryContainer,
        labelColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSecondaryContainer
    ): androidx.compose.material3.ChipColors {
        return object : androidx.compose.material3.ChipColors {
            override val containerColor: androidx.compose.ui.graphics.Color = containerColor
            override val labelColor: androidx.compose.ui.graphics.Color = labelColor
            override val leadingIconContentColor: androidx.compose.ui.graphics.Color = labelColor
            override val trailingIconContentColor: androidx.compose.ui.graphics.Color = labelColor
            override val disabledContainerColor: androidx.compose.ui.graphics.Color = containerColor.copy(alpha = 0.38f)
            override val disabledLabelColor: androidx.compose.ui.graphics.Color = labelColor.copy(alpha = 0.38f)
            override val disabledLeadingIconContentColor: androidx.compose.ui.graphics.Color = labelColor.copy(alpha = 0.38f)
            override val disabledTrailingIconContentColor: androidx.compose.ui.graphics.Color = labelColor.copy(alpha = 0.38f)
        }
    }
}
