package com.atta.myapp.sms

import java.util.regex.Pattern

object SmsExpenseParser {
    private val amountRegex = Pattern.compile("(?i)(?:INR|Rs\.?|USD|\u00A3|GBP|\$)?\s*([0-9]+(?:\\.[0-9]{1,2})?)")
    private val spentWords = Pattern.compile("(?i)(spent|debited|purchase|purchased|used|txn|transaction)")

    fun parseAmount(text: String): Double? {
        val m = amountRegex.matcher(text.replace(",", ""))
        var last: Double? = null
        while (m.find()) {
            val v = m.group(1)?.toDoubleOrNull()
            if (v != null) last = v
        }
        return last
    }

    fun looksLikeExpense(text: String): Boolean = spentWords.matcher(text).find()
}
