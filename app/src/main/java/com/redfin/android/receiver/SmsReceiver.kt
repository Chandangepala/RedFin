package com.redfin.android.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telephony.SmsMessage
import android.util.Log
import com.redfin.android.data.AppDatabase
import com.redfin.android.util.SmsParser
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver : BroadcastReceiver() {
    
    companion object {
        private const val TAG = "SmsReceiver"
    }
    
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            
            messages?.forEach { smsMessage ->
                processSmsMessage(context, smsMessage)
            }
        }
    }
    
    private fun processSmsMessage(context: Context, smsMessage: SmsMessage) {
        val sender = smsMessage.originatingAddress ?: "Unknown"
        val messageBody = smsMessage.messageBody
        val timestamp = smsMessage.timestampMillis
        
        Log.d(TAG, "Received SMS from: $sender")
        Log.d(TAG, "Message: $messageBody")
        
        // Parse the SMS for transaction data
        val transaction = SmsParser.parseSms(messageBody, sender, timestamp)
        
        if (transaction != null) {
            Log.d(TAG, "Parsed transaction: ${transaction.amount} ${transaction.type} from ${transaction.source}")
            
            // Save to database in background
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val database = AppDatabase.getDatabase(context)
                    database.transactionDao().insertTransaction(transaction)
                    Log.d(TAG, "Transaction saved to database")
                } catch (e: Exception) {
                    Log.e(TAG, "Error saving transaction to database", e)
                }
            }
        } else {
            Log.d(TAG, "Could not parse transaction from SMS")
        }
    }
}
