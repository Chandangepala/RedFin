package com.redfin.android.repository

import com.redfin.android.data.AppDatabase
import com.redfin.android.data.Transaction
import com.redfin.android.data.TransactionCategory
import com.redfin.android.data.TransactionType
import kotlinx.coroutines.flow.Flow

class TransactionRepository(
    private val database: AppDatabase
) {
    
    private val transactionDao = database.transactionDao()
    
    fun getAllTransactions(): Flow<List<Transaction>> {
        return transactionDao.getAllTransactions()
    }
    
    fun getTransactionsByType(type: TransactionType): Flow<List<Transaction>> {
        return transactionDao.getTransactionsByType(type)
    }
    
    fun getTransactionsByCategory(category: TransactionCategory): Flow<List<Transaction>> {
        return transactionDao.getTransactionsByCategory(category)
    }
    
    fun getTotalAmountByType(type: TransactionType): Flow<Double?> {
        return transactionDao.getTotalAmountByType(type)
    }
    
    fun getTotalAmountByCategory(category: TransactionCategory): Flow<Double?> {
        return transactionDao.getTotalAmountByCategory(category)
    }
    
    suspend fun insertTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(transaction)
    }
    
    suspend fun insertTransactions(transactions: List<Transaction>) {
        transactionDao.insertTransactions(transactions)
    }
    
    suspend fun updateTransaction(transaction: Transaction) {
        transactionDao.updateTransaction(transaction)
    }
    
    suspend fun deleteTransaction(transaction: Transaction) {
        transactionDao.deleteTransaction(transaction)
    }
    
    suspend fun deleteAllTransactions() {
        transactionDao.deleteAllTransactions()
    }
    
    suspend fun getUnprocessedTransactions(): List<Transaction> {
        return transactionDao.getUnprocessedTransactions()
    }
    
    suspend fun markAsProcessed(transactionId: Long) {
        transactionDao.markAsProcessed(transactionId)
    }
}
