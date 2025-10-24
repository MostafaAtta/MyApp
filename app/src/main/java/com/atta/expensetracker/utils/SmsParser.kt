package com.atta.expensetracker.utils

import java.text.SimpleDateFormat
import java.util.*

object SmsParser {
    
    data class ParsedTransaction(
        val amount: Double,
        val merchant: String,
        val accountInfo: String?,
        val date: Long,
        val rawSmsText: String
    )
    
    /**
     * Check if SMS is from a bank and contains transaction info
     */
    fun isBankTransactionSms(sender: String, message: String): Boolean {
        val lowerMessage = message.lowercase()
        val lowerSender = sender.lowercase()
        
        // Common bank sender patterns
        val bankSenderKeywords = listOf(
            "bank", "hsbc", "barclays", "lloyds", "natwest", "rbs", "santander",
            "nationwide", "halifax", "tsb", "monzo", "revolut", "starling",
            "metro", "first direct", "virgin money", "co-op", "chase"
        )
        
        // Transaction keywords
        val transactionKeywords = listOf(
            "spent", "paid", "payment", "purchase", "transaction", "debit",
            "debited", "withdrawn", "charge", "charged", "balance"
        )
        
        val hasBankSender = bankSenderKeywords.any { lowerSender.contains(it) }
        val hasTransactionKeyword = transactionKeywords.any { lowerMessage.contains(it) }
        val hasAmount = containsAmount(message)
        
        return (hasBankSender || hasTransactionKeyword) && hasAmount
    }
    
    /**
     * Parse bank SMS to extract transaction details
     */
    fun parseBankSms(message: String): ParsedTransaction? {
        if (!containsAmount(message)) return null
        
        val amount = extractAmount(message) ?: return null
        val merchant = extractMerchant(message)
        val accountInfo = extractAccountInfo(message)
        val date = System.currentTimeMillis()
        
        return ParsedTransaction(
            amount = amount,
            merchant = merchant,
            accountInfo = accountInfo,
            date = date,
            rawSmsText = message
        )
    }
    
    private fun containsAmount(message: String): Boolean {
        val amountPattern = Regex("""(?:GBP|£|pounds?)\s*(\d+(?:,\d{3})*(?:\.\d{2})?)|\b(\d+(?:,\d{3})*(?:\.\d{2})?)\s*(?:GBP|£|pounds?)""", RegexOption.IGNORE_CASE)
        return amountPattern.find(message) != null
    }
    
    private fun extractAmount(message: String): Double? {
        // Pattern 1: £100.00 or GBP 100.00
        val pattern1 = Regex("""(?:GBP|£)\s*(\d+(?:,\d{3})*(?:\.\d{2})?)""", RegexOption.IGNORE_CASE)
        pattern1.find(message)?.let { match ->
            val amountStr = match.groupValues[1].replace(",", "")
            return amountStr.toDoubleOrNull()
        }
        
        // Pattern 2: 100.00 GBP or 100.00 pounds
        val pattern2 = Regex("""(\d+(?:,\d{3})*(?:\.\d{2})?)\s*(?:GBP|£|pounds?)""", RegexOption.IGNORE_CASE)
        pattern2.find(message)?.let { match ->
            val amountStr = match.groupValues[1].replace(",", "")
            return amountStr.toDoubleOrNull()
        }
        
        // Pattern 3: spent/paid/debit of 100.00
        val pattern3 = Regex("""(?:spent|paid|payment|debit|withdrawn|charge)\s+(?:of\s+)?(?:GBP|£)?\s*(\d+(?:,\d{3})*(?:\.\d{2})?)""", RegexOption.IGNORE_CASE)
        pattern3.find(message)?.let { match ->
            val amountStr = match.groupValues[1].replace(",", "")
            return amountStr.toDoubleOrNull()
        }
        
        return null
    }
    
    private fun extractMerchant(message: String): String {
        // Pattern 1: "at MERCHANT NAME"
        val atPattern = Regex("""at\s+([A-Z][A-Za-z0-9\s&'-]+)(?:\s+on|\s+for|\s+was|\.)""", RegexOption.IGNORE_CASE)
        atPattern.find(message)?.let { match ->
            return match.groupValues[1].trim()
        }
        
        // Pattern 2: "to MERCHANT NAME"
        val toPattern = Regex("""to\s+([A-Z][A-Za-z0-9\s&'-]+)(?:\s+on|\s+for|\s+was|\.)""", RegexOption.IGNORE_CASE)
        toPattern.find(message)?.let { match ->
            return match.groupValues[1].trim()
        }
        
        // Pattern 3: "from your account for MERCHANT"
        val forPattern = Regex("""for\s+([A-Z][A-Za-z0-9\s&'-]+)""", RegexOption.IGNORE_CASE)
        forPattern.find(message)?.let { match ->
            return match.groupValues[1].trim()
        }
        
        return ""
    }
    
    private fun extractAccountInfo(message: String): String? {
        // Pattern 1: "a/c ****1234" or "account ending 1234"
        val accountPattern = Regex("""(?:a/c|account|card)[\s\*]*(?:ending|no\.|number)?[\s\*]*(\d{4})""", RegexOption.IGNORE_CASE)
        accountPattern.find(message)?.let { match ->
            return "****${match.groupValues[1]}"
        }
        
        return null
    }
    
    /**
     * Suggest category based on merchant name
     */
    fun suggestCategory(merchant: String): String? {
        val lowerMerchant = merchant.lowercase()
        
        val categoryKeywords = mapOf(
            "Groceries" to listOf("tesco", "sainsbury", "asda", "morrisons", "lidl", "aldi", "waitrose", "marks & spencer", "m&s", "grocery", "supermarket", "co-op"),
            "Transport" to listOf("uber", "taxi", "tfl", "transport", "train", "bus", "petrol", "shell", "bp", "esso", "parking"),
            "Food & Drinks" to listOf("restaurant", "cafe", "coffee", "starbucks", "costa", "nero", "pret", "mcdonald", "kfc", "burger", "pizza", "subway", "nando", "pub", "bar"),
            "Rent & Bills" to listOf("rent", "council", "utility", "electric", "gas", "water", "internet", "broadband", "phone", "mobile"),
            "Entertainment" to listOf("cinema", "netflix", "spotify", "amazon prime", "disney", "theatre", "gym", "fitness"),
            "Health" to listOf("pharmacy", "boots", "superdrug", "hospital", "doctor", "dentist", "medical"),
            "Shopping" to listOf("amazon", "ebay", "argos", "john lewis", "primark", "zara", "h&m", "next", "shop", "store")
        )
        
        for ((category, keywords) in categoryKeywords) {
            if (keywords.any { lowerMerchant.contains(it) }) {
                return category
            }
        }
        
        return null
    }
}
