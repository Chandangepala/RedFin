package com.redfin.android.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val type: TransactionType,
    val date: Date,
    val source: String,
    val category: TransactionCategory,
    val description: String,
    val smsBody: String,
    val sender: String,
    val isProcessed: Boolean = false
)

enum class TransactionType {
    CREDIT, DEBIT
}

enum class TransactionCategory {
    SHOPPING,
    FOOD,
    BILLS,
    TRANSPORT,
    ENTERTAINMENT,
    HEALTH,
    EDUCATION,
    OTHER
}
