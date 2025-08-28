package com.redfin.android.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.redfin.android.data.Transaction
import com.redfin.android.data.TransactionCategory
import com.redfin.android.data.TransactionType
import com.redfin.android.repository.TransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class TransactionViewModel(
    private val repository: TransactionRepository
) : ViewModel() {
    
    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()
    
    private val _totalCredit = MutableStateFlow(0.0)
    val totalCredit: StateFlow<Double> = _totalCredit.asStateFlow()
    
    private val _totalDebit = MutableStateFlow(0.0)
    val totalDebit: StateFlow<Double> = _totalDebit.asStateFlow()
    
    private val _categoryTotals = MutableStateFlow<Map<TransactionCategory, Double>>(emptyMap())
    val categoryTotals: StateFlow<Map<TransactionCategory, Double>> = _categoryTotals.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    init {
        loadTransactions()
        loadTotals()
    }
    
    fun loadTransactions() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                repository.getAllTransactions()
                    .onStart { _isLoading.value = true }
                    .catch { exception ->
                        _error.value = "Failed to load transactions: ${exception.message}"
                        _isLoading.value = false
                    }
                    .collect { transactionList ->
                        _transactions.value = transactionList
                        _isLoading.value = false
                    }
            } catch (e: Exception) {
                _error.value = "Failed to load transactions: ${e.message}"
                _isLoading.value = false
            }
        }
    }
    
    fun loadTotals() {
        viewModelScope.launch {
            try {
                // Load credit total
                repository.getTotalAmountByType(TransactionType.CREDIT)
                    .catch { exception ->
                        _error.value = "Failed to load credit total: ${exception.message}"
                    }
                    .collect { total ->
                        _totalCredit.value = total ?: 0.0
                    }
                
                // Load debit total
                repository.getTotalAmountByType(TransactionType.DEBIT)
                    .catch { exception ->
                        _error.value = "Failed to load debit total: ${exception.message}"
                    }
                    .collect { total ->
                        _totalDebit.value = total ?: 0.0
                    }
                
                // Load category totals
                val categoryMap = mutableMapOf<TransactionCategory, Double>()
                TransactionCategory.values().forEach { category ->
                    repository.getTotalAmountByCategory(category)
                        .catch { exception ->
                            _error.value = "Failed to load category totals: ${exception.message}"
                        }
                        .collect { total ->
                            categoryMap[category] = total ?: 0.0
                            _categoryTotals.value = categoryMap.toMap()
                        }
                }
            } catch (e: Exception) {
                _error.value = "Failed to load totals: ${e.message}"
            }
        }
    }
    
    fun getTransactionsByCategory(category: TransactionCategory) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                repository.getTransactionsByCategory(category)
                    .onStart { _isLoading.value = true }
                    .catch { exception ->
                        _error.value = "Failed to load transactions: ${exception.message}"
                        _isLoading.value = false
                    }
                    .collect { transactionList ->
                        _transactions.value = transactionList
                        _isLoading.value = false
                    }
            } catch (e: Exception) {
                _error.value = "Failed to load transactions: ${e.message}"
                _isLoading.value = false
            }
        }
    }
    
    fun getTransactionsByType(type: TransactionType) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                repository.getTransactionsByType(type)
                    .onStart { _isLoading.value = true }
                    .catch { exception ->
                        _error.value = "Failed to load transactions: ${exception.message}"
                        _isLoading.value = false
                    }
                    .collect { transactionList ->
                        _transactions.value = transactionList
                        _isLoading.value = false
                    }
            } catch (e: Exception) {
                _error.value = "Failed to load transactions: ${e.message}"
                _isLoading.value = false
            }
        }
    }
    
    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            try {
                repository.deleteTransaction(transaction)
                // Reload data after deletion
                loadTransactions()
                loadTotals()
            } catch (e: Exception) {
                _error.value = "Failed to delete transaction: ${e.message}"
            }
        }
    }
    
    fun clearAllTransactions() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.deleteAllTransactions()
                // Reset all data after clearing
                _transactions.value = emptyList()
                _totalCredit.value = 0.0
                _totalDebit.value = 0.0
                _categoryTotals.value = emptyMap()
                _isLoading.value = false
            } catch (e: Exception) {
                _error.value = "Failed to clear transactions: ${e.message}"
                _isLoading.value = false
            }
        }
    }
    
    fun getBalance(): Double {
        return _totalCredit.value - _totalDebit.value
    }
    
    fun clearError() {
        _error.value = null
    }
}
