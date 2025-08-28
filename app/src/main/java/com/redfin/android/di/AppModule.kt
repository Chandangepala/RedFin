package com.redfin.android.di

import android.content.Context
import com.redfin.android.data.AppDatabase
import com.redfin.android.repository.TransactionRepository

object AppModule {
    
    fun provideDatabase(context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }
    
    fun provideTransactionRepository(context: Context): TransactionRepository {
        val database = provideDatabase(context)
        return TransactionRepository(database)
    }
}
