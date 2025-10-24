package com.atta.expensetracker.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseSource
import com.atta.expensetracker.data.entity.ExpenseStatus
import com.atta.expensetracker.data.repository.CategoryRepository
import com.atta.expensetracker.data.repository.ExpenseRepository
import com.atta.expensetracker.utils.SmsParser
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SmsReceiver : BroadcastReceiver() {
    
    @Inject
    lateinit var expenseRepository: ExpenseRepository
    
    @Inject
    lateinit var categoryRepository: CategoryRepository
    
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    
    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent?.action == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            
            for (sms in messages) {
                val sender = sms.displayOriginatingAddress ?: ""
                val messageBody = sms.messageBody ?: ""
                
                Log.d("SmsReceiver", "Received SMS from: $sender")
                Log.d("SmsReceiver", "Message: $messageBody")
                
                // Check if it's a bank transaction SMS
                if (SmsParser.isBankTransactionSms(sender, messageBody)) {
                    Log.d("SmsReceiver", "Detected bank transaction SMS")
                    
                    // Parse the SMS
                    val parsed = SmsParser.parseBankSms(messageBody)
                    
                    if (parsed != null) {
                        Log.d("SmsReceiver", "Parsed transaction: ${parsed.amount} at ${parsed.merchant}")
                        
                        // Save as draft expense
                        scope.launch {
                            try {
                                // Try to find matching category
                                val suggestedCategory = SmsParser.suggestCategory(parsed.merchant)
                                val categories = categoryRepository.getAllCategories()
                                
                                var categoryId: Long? = null
                                categories.collect { categoryList ->
                                    if (suggestedCategory != null) {
                                        categoryId = categoryList.find { it.name == suggestedCategory }?.id
                                    }
                                    if (categoryId == null && categoryList.isNotEmpty()) {
                                        // Default to "Others" or first category
                                        categoryId = categoryList.find { it.name == "Others" }?.id 
                                            ?: categoryList.first().id
                                    }
                                }
                                
                                val expense = Expense(
                                    amount = parsed.amount,
                                    categoryId = categoryId,
                                    accountId = null,
                                    description = parsed.accountInfo ?: "",
                                    merchant = parsed.merchant,
                                    date = parsed.date,
                                    source = ExpenseSource.SMS,
                                    status = ExpenseStatus.DRAFT,
                                    rawSmsText = parsed.rawSmsText
                                )
                                
                                expenseRepository.insertExpense(expense)
                                Log.d("SmsReceiver", "Draft expense created successfully")
                                
                                // TODO: Show notification to user
                            } catch (e: Exception) {
                                Log.e("SmsReceiver", "Error creating draft expense", e)
                            }
                        }
                    } else {
                        Log.d("SmsReceiver", "Failed to parse SMS")
                    }
                }
            }
        }
    }
}
