package com.atta.expensetracker.service

import android.telephony.SmsMessage
import com.atta.expensetracker.data.entity.Expense
import com.atta.expensetracker.data.entity.ExpenseSource
import com.atta.expensetracker.data.entity.ExpenseStatus
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.regex.Pattern
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SmsParsingService @Inject constructor() {

    private val bankPatterns = listOf(
        Pattern.compile("(?i).*(?:spent|debited|purchase|payment|transaction).*?(\\d+(?:\\.\\d{2})?)\\s*(?:pounds?|gbp|£|\\$|dollars?|euros?|€)", Pattern.CASE_INSENSITIVE),
        Pattern.compile("(?i).*?(\\d+(?:\\.\\d{2})?)\\s*(?:pounds?|gbp|£|\\$|dollars?|euros?|€).*(?:spent|debited|purchase|payment|transaction)", Pattern.CASE_INSENSITIVE),
        Pattern.compile("(?i).*?(?:spent|debited|purchase|payment|transaction).*?(\\d+(?:\\.\\d{2})?)", Pattern.CASE_INSENSITIVE)
    )

    private val merchantPatterns = listOf(
        Pattern.compile("(?i)at\\s+([A-Za-z0-9\\s&'-]+?)(?:\\s+on|\\s+at|\\s+for|$)", Pattern.CASE_INSENSITIVE),
        Pattern.compile("(?i)from\\s+([A-Za-z0-9\\s&'-]+?)(?:\\s+on|\\s+at|\\s+for|$)", Pattern.CASE_INSENSITIVE),
        Pattern.compile("(?i)to\\s+([A-Za-z0-9\\s&'-]+?)(?:\\s+on|\\s+at|\\s+for|$)", Pattern.CASE_INSENSITIVE)
    )

    private val categoryKeywords = mapOf(
        "groceries" to listOf("grocery", "supermarket", "food", "tesco", "sainsbury", "asda", "morrisons"),
        "transport" to listOf("uber", "taxi", "bus", "train", "tube", "fuel", "petrol", "gas"),
        "food & drinks" to listOf("restaurant", "cafe", "coffee", "pub", "bar", "takeaway", "delivery"),
        "entertainment" to listOf("cinema", "movie", "netflix", "spotify", "game", "entertainment"),
        "health" to listOf("pharmacy", "doctor", "medical", "health", "medicine"),
        "rent & bills" to listOf("rent", "bill", "electricity", "gas", "water", "internet", "phone")
    )

    fun parseSms(smsMessage: SmsMessage): ParsedExpense? {
        val messageBody = smsMessage.messageBody ?: return null
        val sender = smsMessage.originatingAddress ?: return null

        // Check if this looks like a bank transaction SMS
        if (!isBankTransaction(messageBody)) return null

        val amount = extractAmount(messageBody) ?: return null
        val merchant = extractMerchant(messageBody)
        val category = categorizeExpense(messageBody, merchant)
        val date = extractDate(messageBody) ?: LocalDateTime.now()

        return ParsedExpense(
            amount = amount,
            category = category,
            account = "Bank Account", // Default account for SMS expenses
            date = date,
            description = messageBody,
            merchant = merchant,
            source = ExpenseSource.SMS,
            status = ExpenseStatus.DRAFT
        )
    }

    private fun isBankTransaction(message: String): Boolean {
        val bankKeywords = listOf(
            "spent", "debited", "purchase", "payment", "transaction", "card", "account",
            "balance", "withdrawal", "atm", "pos", "online", "transfer"
        )
        return bankKeywords.any { keyword ->
            message.contains(keyword, ignoreCase = true)
        }
    }

    private fun extractAmount(message: String): Double? {
        for (pattern in bankPatterns) {
            val matcher = pattern.matcher(message)
            if (matcher.find()) {
                val amountStr = matcher.group(1)
                return amountStr?.toDoubleOrNull()
            }
        }
        return null
    }

    private fun extractMerchant(message: String): String? {
        for (pattern in merchantPatterns) {
            val matcher = pattern.matcher(message)
            if (matcher.find()) {
                return matcher.group(1)?.trim()
            }
        }
        return null
    }

    private fun categorizeExpense(message: String, merchant: String?): String {
        val searchText = "${message} ${merchant ?: ""}".lowercase()
        
        for ((category, keywords) in categoryKeywords) {
            if (keywords.any { keyword -> searchText.contains(keyword, ignoreCase = true) }) {
                return category
            }
        }
        return "Others"
    }

    private fun extractDate(message: String): LocalDateTime? {
        val datePatterns = listOf(
            "dd/MM/yyyy",
            "dd-MM-yyyy",
            "dd.MM.yyyy",
            "MM/dd/yyyy",
            "MM-dd-yyyy",
            "MM.dd.yyyy"
        )

        for (pattern in datePatterns) {
            try {
                val formatter = DateTimeFormatter.ofPattern(pattern)
                val regex = pattern.replace("d", "\\d{1,2}").replace("M", "\\d{1,2}").replace("y", "\\d{4}")
                val matcher = Pattern.compile(regex).matcher(message)
                if (matcher.find()) {
                    val dateStr = matcher.group()
                    return LocalDateTime.parse("$dateStr 00:00", DateTimeFormatter.ofPattern("$pattern HH:mm"))
                }
            } catch (e: Exception) {
                // Continue to next pattern
            }
        }
        return null
    }
}

data class ParsedExpense(
    val amount: Double,
    val category: String,
    val account: String,
    val date: LocalDateTime,
    val description: String,
    val merchant: String?,
    val source: ExpenseSource,
    val status: ExpenseStatus
)