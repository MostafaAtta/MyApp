package com.atta.expensetracker.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telephony.SmsMessage
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.repository.ExpenseRepository
import com.atta.expensetracker.service.SmsParsingService
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SmsReceiver : BroadcastReceiver() {

    @Inject
    lateinit var smsParsingService: SmsParsingService

    @Inject
    lateinit var expenseRepository: ExpenseRepository

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            
            for (message in messages) {
                val parsedExpense = smsParsingService.parseSms(message)
                if (parsedExpense != null) {
                    CoroutineScope(Dispatchers.IO).launch {
                        val expense = Expense(
                            amount = parsedExpense.amount,
                            category = parsedExpense.category,
                            account = parsedExpense.account,
                            date = parsedExpense.date,
                            description = parsedExpense.description,
                            source = parsedExpense.source,
                            status = parsedExpense.status,
                            merchant = parsedExpense.merchant
                        )
                        expenseRepository.insertExpense(expense)
                    }
                }
            }
        }
    }
}