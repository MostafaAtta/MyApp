package com.atta.myapp.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Telephony
import android.telephony.SmsMessage
import com.atta.myapp.data.repository.ExpenseRepository
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SmsReceiver : BroadcastReceiver() {
    @Inject lateinit var repo: ExpenseRepository

    override fun onReceive(context: Context, intent: Intent) {
        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION != intent.action) return
        val bundle: Bundle? = intent.extras
        val pdus = bundle?.get("pdus") as? Array<*>
        val format = bundle?.getString("format")
        val messages = mutableListOf<SmsMessage>()
        if (pdus != null) {
            for (pdu in pdus) {
                val msg = SmsMessage.createFromPdu(pdu as ByteArray, format)
                messages.add(msg)
            }
        }
        val body = messages.joinToString(separator = " ") { it.messageBody }
        val from = messages.firstOrNull()?.originatingAddress.orEmpty()
        if (SmsExpenseParser.looksLikeExpense(body)) {
            val amount = SmsExpenseParser.parseAmount(body)
            if (amount != null) {
                CoroutineScope(Dispatchers.IO).launch {
                    repo.addDraftFromSms(amount = amount, merchant = from, date = System.currentTimeMillis())
                }
            }
        }
    }
}
