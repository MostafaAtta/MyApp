package com.atta.expensetracker.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.atta.expensetracker.data.entity.ExpenseSource
import com.atta.expensetracker.ui.components.VoiceInputButton
import com.atta.expensetracker.ui.viewmodel.AddExpenseViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(
    navController: NavController,
    viewModel: AddExpenseViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val accounts by viewModel.accounts.collectAsState()

    LaunchedEffect(Unit) {
        // Set default values if not set
        if (uiState.category.isEmpty() && categories.isNotEmpty()) {
            viewModel.updateCategory(categories.first().name)
        }
        if (uiState.account.isEmpty() && accounts.isNotEmpty()) {
            viewModel.updateAccount(accounts.first().name)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Expense") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Voice input section
            Card {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Voice Input",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    VoiceInputButton(
                        onVoiceResult = { text ->
                            parseVoiceInput(text, viewModel)
                        }
                    )
                }
            }

            // Amount input
            OutlinedTextField(
                value = uiState.amount,
                onValueChange = viewModel::updateAmount,
                label = { Text("Amount") },
                leadingIcon = { Icon(Icons.Default.AttachMoney, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.amount.isBlank() && uiState.error != null
            )

            // Category dropdown
            var categoryExpanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = categoryExpanded,
                onExpandedChange = { categoryExpanded = !categoryExpanded }
            ) {
                OutlinedTextField(
                    value = uiState.category,
                    onValueChange = { },
                    readOnly = true,
                    label = { Text("Category") },
                    leadingIcon = { Icon(Icons.Default.Category, contentDescription = null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    isError = uiState.category.isBlank() && uiState.error != null
                )
                ExposedDropdownMenu(
                    expanded = categoryExpanded,
                    onDismissRequest = { categoryExpanded = false }
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.name) },
                            onClick = {
                                viewModel.updateCategory(category.name)
                                categoryExpanded = false
                            }
                        )
                    }
                }
            }

            // Account dropdown
            var accountExpanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = accountExpanded,
                onExpandedChange = { accountExpanded = !accountExpanded }
            ) {
                OutlinedTextField(
                    value = uiState.account,
                    onValueChange = { },
                    readOnly = true,
                    label = { Text("Account") },
                    leadingIcon = { Icon(Icons.Default.AccountBalance, contentDescription = null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = accountExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    isError = uiState.account.isBlank() && uiState.error != null
                )
                ExposedDropdownMenu(
                    expanded = accountExpanded,
                    onDismissRequest = { accountExpanded = false }
                ) {
                    accounts.forEach { account ->
                        DropdownMenuItem(
                            text = { Text(account.name) },
                            onClick = {
                                viewModel.updateAccount(account.name)
                                accountExpanded = false
                            }
                        )
                    }
                }
            }

            // Description input
            OutlinedTextField(
                value = uiState.description,
                onValueChange = viewModel::updateDescription,
                label = { Text("Description") },
                leadingIcon = { Icon(Icons.Default.Description, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.description.isBlank() && uiState.error != null
            )

            // Merchant input (optional)
            OutlinedTextField(
                value = uiState.merchant,
                onValueChange = viewModel::updateMerchant,
                label = { Text("Merchant (Optional)") },
                leadingIcon = { Icon(Icons.Default.Store, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )

            // Date input
            OutlinedTextField(
                value = uiState.date.format(DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")),
                onValueChange = { },
                label = { Text("Date") },
                leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Error message
            uiState.error?.let { error ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            // Save button
            Button(
                onClick = {
                    viewModel.saveExpense()
                    if (uiState.error == null) {
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Save, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Save Expense")
            }
        }
    }
}

private fun parseVoiceInput(text: String, viewModel: AddExpenseViewModel) {
    // Simple voice parsing - extract amount and category
    val amountRegex = Regex("(\\d+(?:\\.\\d{2})?)\\s*(?:pounds?|gbp|£|\\$|dollars?|euros?|€)")
    val amountMatch = amountRegex.find(text)
    if (amountMatch != null) {
        viewModel.updateAmount(amountMatch.groupValues[1])
    }

    // Extract category keywords
    val categoryKeywords = mapOf(
        "groceries" to "Groceries",
        "transport" to "Transport",
        "food" to "Food & Drinks",
        "entertainment" to "Entertainment",
        "health" to "Health",
        "rent" to "Rent & Bills"
    )

    val lowerText = text.lowercase()
    for ((keyword, category) in categoryKeywords) {
        if (lowerText.contains(keyword)) {
            viewModel.updateCategory(category)
            break
        }
    }

    // Set description to the full text
    viewModel.updateDescription(text)
    viewModel.setSource(ExpenseSource.VOICE)
}