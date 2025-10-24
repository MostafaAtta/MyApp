package com.atta.expensetracker.utils

import android.content.Context
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import java.util.*

object VoiceRecognitionHelper {
    
    fun createSpeechRecognizerIntent(): Intent {
        return Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Say your expense...")
        }
    }
    
    fun isAvailable(context: Context): Boolean {
        return SpeechRecognizer.isRecognitionAvailable(context)
    }
    
    /**
     * Parse voice text to extract expense details
     * Examples:
     * - "I spent 50 pounds on groceries"
     * - "Paid 25 for coffee"
     * - "200 pounds rent"
     */
    data class ParsedExpense(
        val amount: Double?,
        val category: String?,
        val description: String?
    )
    
    fun parseVoiceText(text: String): ParsedExpense {
        val lowercaseText = text.lowercase()
        
        // Extract amount
        val amountRegex = Regex("""(\d+(?:\.\d{1,2})?)""")
        val amountMatch = amountRegex.find(lowercaseText)
        val amount = amountMatch?.groupValues?.get(1)?.toDoubleOrNull()
        
        // Extract category keywords
        val categoryKeywords = mapOf(
            "groceries" to "Groceries",
            "grocery" to "Groceries",
            "food" to "Food & Drinks",
            "coffee" to "Food & Drinks",
            "restaurant" to "Food & Drinks",
            "lunch" to "Food & Drinks",
            "dinner" to "Food & Drinks",
            "transport" to "Transport",
            "taxi" to "Transport",
            "uber" to "Transport",
            "bus" to "Transport",
            "train" to "Transport",
            "rent" to "Rent & Bills",
            "bill" to "Rent & Bills",
            "electricity" to "Rent & Bills",
            "water" to "Rent & Bills",
            "entertainment" to "Entertainment",
            "movie" to "Entertainment",
            "shopping" to "Shopping",
            "health" to "Health",
            "medicine" to "Health",
            "doctor" to "Health"
        )
        
        var detectedCategory: String? = null
        for ((keyword, category) in categoryKeywords) {
            if (lowercaseText.contains(keyword)) {
                detectedCategory = category
                break
            }
        }
        
        // Clean description (remove currency words and "spent", "paid", etc.)
        var description = text
            .replace(Regex("""(\d+(?:\.\d{1,2})?)"""), "")
            .replace(Regex("""(pounds?|gbp|dollars?|usd|euros?|eur)""", RegexOption.IGNORE_CASE), "")
            .replace(Regex("""(spent|paid|paying|for|on|i|a)""", RegexOption.IGNORE_CASE), "")
            .trim()
            .replace(Regex("""\s+"""), " ")
        
        if (description.isEmpty()) {
            description = detectedCategory ?: ""
        }
        
        return ParsedExpense(amount, detectedCategory, description)
    }
}
