package com.atta.myapp.voice

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.regex.Pattern

object VoiceExpenseParser {
    private val amountRegex = Pattern.compile("(?i)(?:pounds|pound|gbp|\u00A3|dollars|usd|\$)?\s*([0-9]+(?:\\.[0-9]{1,2})?)")
    private val categoryKeywords = mapOf(
        "groceries" to "Groceries",
        "grocery" to "Groceries",
        "transport" to "Transport",
        "uber" to "Transport",
        "taxi" to "Transport",
        "food" to "Food & Drinks",
        "drinks" to "Food & Drinks",
        "coffee" to "Food & Drinks",
        "rent" to "Rent & Bills",
        "bills" to "Rent & Bills",
        "entertainment" to "Entertainment",
        "movie" to "Entertainment",
        "health" to "Health",
        "medicine" to "Health"
    )

    data class ParsedResult(
        val amount: Double?,
        val categoryName: String?,
        val dateMillis: Long
    )

    fun parse(text: String): ParsedResult {
        val amount = amountRegex.matcher(text.replace(",", "")).let { m ->
            var last: Double? = null
            while (m.find()) last = m.group(1)?.toDoubleOrNull()
            last
        }
        val lowered = text.lowercase(Locale.getDefault())
        val category = categoryKeywords.entries.firstOrNull { lowered.contains(it.key) }?.value
        val now = Calendar.getInstance().timeInMillis
        return ParsedResult(amount, category, now)
    }
}
