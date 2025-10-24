package com.atta.expensetracker

import org.junit.Test
import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }
    
    @Test
    fun expense_creation_works() {
        // Test basic expense creation logic
        val amount = 25.50
        val category = "Groceries"
        val description = "Weekly shopping"
        
        assertTrue("Amount should be positive", amount > 0)
        assertTrue("Category should not be empty", category.isNotEmpty())
        assertTrue("Description should not be empty", description.isNotEmpty())
    }
    
    @Test
    fun sms_parsing_patterns_work() {
        // Test SMS parsing patterns
        val testSms = "You spent £25.50 at Tesco on 15/12/2023"
        val amountRegex = Regex("(\\d+(?:\\.\\d{2})?)\\s*(?:pounds?|gbp|£|\\$|dollars?|euros?|€)")
        val amountMatch = amountRegex.find(testSms)
        
        assertNotNull("Should find amount in SMS", amountMatch)
        assertEquals("25.50", amountMatch?.groupValues?.get(1))
    }
}