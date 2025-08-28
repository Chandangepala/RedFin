package com.redfin.android.util

import com.redfin.android.data.Transaction
import com.redfin.android.data.TransactionCategory
import com.redfin.android.data.TransactionType
import java.util.Date
import java.util.regex.Pattern

object SmsParser {
    
    // Common patterns for Indian banks and UPI
    private val AMOUNT_PATTERNS = listOf(
        Pattern.compile("(?:Rs\\.?|₹|INR)\\s*([0-9,]+(?:\\.\\d{2})?)", Pattern.CASE_INSENSITIVE),
        Pattern.compile("(?:amount|amt|credited|debited|paid)\\s*:?\\s*(?:Rs\\.?|₹|INR)?\\s*([0-9,]+(?:\\.\\d{2})?)", Pattern.CASE_INSENSITIVE),
        Pattern.compile("([0-9,]+(?:\\.\\d{2})?)\\s*(?:Rs\\.?|₹|INR)", Pattern.CASE_INSENSITIVE)
    )
    
    private val CREDIT_PATTERNS = listOf(
        Pattern.compile("credited|received|deposited|added", Pattern.CASE_INSENSITIVE),
        Pattern.compile("credit|incoming", Pattern.CASE_INSENSITIVE)
    )
    
    private val DEBIT_PATTERNS = listOf(
        Pattern.compile("debited|spent|paid|deducted|withdrawn", Pattern.CASE_INSENSITIVE),
        Pattern.compile("debit|outgoing|purchase", Pattern.CASE_INSENSITIVE)
    )
    
    private val UPI_PATTERNS = listOf(
        Pattern.compile("upi", Pattern.CASE_INSENSITIVE),
        Pattern.compile("vpa", Pattern.CASE_INSENSITIVE),
        Pattern.compile("upi ref", Pattern.CASE_INSENSITIVE)
    )
    
    private val BANK_PATTERNS = listOf(
        Pattern.compile("(?:hdfc|sbi|icici|axis|kotak|pnb|canara|union|bank of baroda|bob)", Pattern.CASE_INSENSITIVE),
        Pattern.compile("(?:atm|card|account|ac)", Pattern.CASE_INSENSITIVE)
    )
    
    fun parseSms(smsBody: String, sender: String, timestamp: Long): Transaction? {
        try {
            val amount = extractAmount(smsBody) ?: return null
            val type = determineTransactionType(smsBody)
            val source = determineSource(smsBody, sender)
            val category = categorizeTransaction(smsBody)
            val description = extractDescription(smsBody)
            
            return Transaction(
                amount = amount,
                type = type,
                date = Date(timestamp),
                source = source,
                category = category,
                description = description,
                smsBody = smsBody,
                sender = sender
            )
        } catch (e: Exception) {
            return null
        }
    }
    
    private fun extractAmount(smsBody: String): Double? {
        for (pattern in AMOUNT_PATTERNS) {
            val matcher = pattern.matcher(smsBody)
            if (matcher.find()) {
                val amountStr = matcher.group(1)?.replace(",", "")
                return amountStr?.toDoubleOrNull()
            }
        }
        return null
    }
    
    private fun determineTransactionType(smsBody: String): TransactionType {
        val body = smsBody.lowercase()
        
        // Check for credit patterns
        for (pattern in CREDIT_PATTERNS) {
            if (pattern.matcher(body).find()) {
                return TransactionType.CREDIT
            }
        }
        
        // Check for debit patterns
        for (pattern in DEBIT_PATTERNS) {
            if (pattern.matcher(body).find()) {
                return TransactionType.DEBIT
            }
        }
        
        // Default to debit if no clear pattern found
        return TransactionType.DEBIT
    }
    
    private fun determineSource(smsBody: String, sender: String): String {
        val body = smsBody.lowercase()
        
        // Check for UPI patterns
        for (pattern in UPI_PATTERNS) {
            if (pattern.matcher(body).find()) {
                return "UPI"
            }
        }
        
        // Check for bank patterns
        for (pattern in BANK_PATTERNS) {
            val matcher = pattern.matcher(body)
            if (matcher.find()) {
                return matcher.group(1)?.uppercase() ?: "Bank"
            }
        }
        
        // Check sender for bank names
        val senderLower = sender.lowercase()
        if (senderLower.contains("hdfc")) return "HDFC Bank"
        if (senderLower.contains("sbi")) return "SBI Bank"
        if (senderLower.contains("icici")) return "ICICI Bank"
        if (senderLower.contains("axis")) return "Axis Bank"
        if (senderLower.contains("kotak")) return "Kotak Bank"
        if (senderLower.contains("pnb")) return "PNB Bank"
        if (senderLower.contains("canara")) return "Canara Bank"
        if (senderLower.contains("union")) return "Union Bank"
        if (senderLower.contains("bob") || senderLower.contains("baroda")) return "Bank of Baroda"
        
        return "Unknown"
    }
    
    private fun categorizeTransaction(smsBody: String): TransactionCategory {
        val body = smsBody.lowercase()
        
        // Shopping patterns
        if (body.contains("amazon") || body.contains("flipkart") || body.contains("myntra") ||
            body.contains("shop") || body.contains("store") || body.contains("mall")) {
            return TransactionCategory.SHOPPING
        }
        
        // Food patterns
        if (body.contains("restaurant") || body.contains("food") || body.contains("swiggy") ||
            body.contains("zomato") || body.contains("cafe") || body.contains("hotel")) {
            return TransactionCategory.FOOD
        }
        
        // Bills patterns
        if (body.contains("bill") || body.contains("electricity") || body.contains("gas") ||
            body.contains("water") || body.contains("mobile") || body.contains("internet") ||
            body.contains("recharge")) {
            return TransactionCategory.BILLS
        }
        
        // Transport patterns
        if (body.contains("uber") || body.contains("ola") || body.contains("metro") ||
            body.contains("bus") || body.contains("train") || body.contains("fuel") ||
            body.contains("petrol") || body.contains("diesel")) {
            return TransactionCategory.TRANSPORT
        }
        
        // Entertainment patterns
        if (body.contains("movie") || body.contains("cinema") || body.contains("netflix") ||
            body.contains("prime") || body.contains("hotstar") || body.contains("game")) {
            return TransactionCategory.ENTERTAINMENT
        }
        
        // Health patterns
        if (body.contains("hospital") || body.contains("pharmacy") || body.contains("medical") ||
            body.contains("doctor") || body.contains("clinic")) {
            return TransactionCategory.HEALTH
        }
        
        // Education patterns
        if (body.contains("school") || body.contains("college") || body.contains("university") ||
            body.contains("course") || body.contains("book") || body.contains("education")) {
            return TransactionCategory.EDUCATION
        }
        
        return TransactionCategory.OTHER
    }
    
    private fun extractDescription(smsBody: String): String {
        // Try to extract meaningful description from SMS
        val lines = smsBody.split("\n")
        for (line in lines) {
            val trimmed = line.trim()
            if (trimmed.isNotEmpty() && !trimmed.contains("Rs") && !trimmed.contains("₹") &&
                !trimmed.contains("INR") && !trimmed.contains("amount") && !trimmed.contains("amt")) {
                return trimmed
            }
        }
        return "Transaction"
    }
}
