package com.mybudget.app.feature.duplicate

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Telephony
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.mybudget.app.MainActivity
import com.mybudget.app.R
import com.mybudget.app.data.AppDatabase
import com.mybudget.app.data.FinancialRepository
import com.mybudget.app.data.TransactionKind
import com.mybudget.app.data.TransactionEntity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class DuplicateSmsReceiver : BroadcastReceiver() {
    @Inject lateinit var database: AppDatabase
    @Inject lateinit var repository: FinancialRepository

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_SAVE_TRANSACTION) {
            saveConfirmedPayment(context, intent)
            return
        }
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
        val prefs = context.getSharedPreferences("my_budget_preferences", Context.MODE_PRIVATE)
        if (!prefs.getBoolean("duplicate_sms_enabled", false)) return
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECEIVE_SMS) != PackageManager.PERMISSION_GRANTED) return
        if (BankSenderAllowlist.count(context) == 0) return

        val pendingResult = goAsync()
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            try {
                val window = prefs.getInt("duplicate_window_minutes", 10).takeIf { it in listOf(5, 10, 15, 30) } ?: 10
                val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
                for (message in messages) {
                    val sender = message.originatingAddress ?: continue
                    if (!BankSenderAllowlist.isAllowed(context, sender)) continue
                    val body = message.messageBody ?: continue
                    val parsed = BankPaymentSmsParser.parse(body) ?: continue
                    val paymentTime = message.timestampMillis.takeIf { it > 0 } ?: System.currentTimeMillis()
                    val timeWindow = window * 60_000L
                    val previous = database.transactionDao()
                        .activeInWindow(TransactionKind.EXPENSE, "PERSONAL", (paymentTime - timeWindow).coerceAtLeast(0), paymentTime + timeWindow)
                        .firstNotNullOfOrNull { transaction ->
                            val reason = DuplicatePaymentDetector.matchReason(
                                incoming = PaymentCandidate(
                                    parsed.amountLaari,
                                    parsed.merchant,
                                    null,
                                    TransactionKind.EXPENSE,
                                    parsed.referenceHash,
                                    paymentTime
                                ),
                                existing = transaction.toCandidate(),
                                windowMinutes = window
                            )
                            reason?.let { transaction to it }
                        } ?: continue

                    val merchant = parsed.merchant ?: "Unknown merchant"
                    val eventId = "sms-${BankPaymentSmsParser.hash(
                        "${parsed.amountLaari}|${merchant.lowercase(Locale.ROOT)}|$paymentTime|${parsed.referenceHash.orEmpty()}"
                    )}"
                    showDuplicateNotification(
                        context = context,
                        amountLaari = parsed.amountLaari,
                        merchant = merchant,
                        currentTime = paymentTime,
                        previous = previous.first,
                        reason = previous.second,
                        eventId = eventId,
                        referenceHash = parsed.referenceHash
                    )
                }
            } catch (exception: Exception) {
                Log.e(TAG, "Local payment alert processing failed.", exception)
                showProcessingFailure(context)
            } finally {
                pendingResult.finish()
            }
        }
    }

    private fun saveConfirmedPayment(context: Context, intent: Intent) {
        val amount = intent.getLongExtra(EXTRA_AMOUNT, 0L)
        val merchant = intent.getStringExtra(EXTRA_MERCHANT)?.take(80).orEmpty()
        val timestamp = intent.getLongExtra(EXTRA_TIMESTAMP, 0L)
        val referenceHash = intent.getStringExtra(EXTRA_REFERENCE_HASH)
        val transactionId = intent.getStringExtra(EXTRA_EVENT_ID)
        if (amount <= 0 || merchant.isBlank() || timestamp <= 0 || transactionId.isNullOrBlank()) {
            showProcessingFailure(context)
            return
        }

        val pendingResult = goAsync()
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            try {
                if (database.transactionDao().findById(transactionId) == null) {
                    repository.addTransaction(
                        amountLaari = amount,
                        description = merchant,
                        category = "Bank payment",
                        mode = "PERSONAL",
                        source = "SMS",
                        kind = TransactionKind.EXPENSE,
                        timestamp = timestamp,
                        referenceHash = referenceHash,
                        transactionId = transactionId
                    )
                }
                NotificationManagerCompat.from(context).cancel(transactionId.hashCode())
            } catch (exception: Exception) {
                Log.e(TAG, "Confirmed payment could not be saved.", exception)
                showProcessingFailure(context)
            } finally {
                pendingResult.finish()
            }
        }
    }

    private fun showDuplicateNotification(
        context: Context,
        amountLaari: Long,
        merchant: String,
        currentTime: Long,
        previous: TransactionEntity,
        reason: String,
        eventId: String,
        referenceHash: String?
    ) {
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26 && manager.getNotificationChannel(CHANNEL_ID) == null) {
            manager.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, "Payment alerts", NotificationManager.IMPORTANCE_DEFAULT)
            )
        }

        val detailsIntent = Intent(context, MainActivity::class.java).apply {
            putExtra(EXTRA_AMOUNT, amountLaari)
            putExtra(EXTRA_MERCHANT, merchant)
            putExtra(EXTRA_TIMESTAMP, currentTime)
            putExtra(EXTRA_PREVIOUS_TIMESTAMP, previous.timestamp)
            putExtra(EXTRA_REASON, reason)
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val detailsPendingIntent = android.app.PendingIntent.getActivity(
            context,
            eventId.hashCode(),
            detailsIntent,
            android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE
        )
        val saveIntent = Intent(context, DuplicateSmsReceiver::class.java).apply {
            action = ACTION_SAVE_TRANSACTION
            putExtra(EXTRA_AMOUNT, amountLaari)
            putExtra(EXTRA_MERCHANT, merchant)
            putExtra(EXTRA_TIMESTAMP, currentTime)
            putExtra(EXTRA_REFERENCE_HASH, referenceHash)
            putExtra(EXTRA_EVENT_ID, eventId)
            putExtra(EXTRA_NOTIFICATION_ID, eventId.hashCode())
        }
        val savePendingIntent = android.app.PendingIntent.getBroadcast(
            context,
            eventId.hashCode(),
            saveIntent,
            android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE
        )
        val previousTime = android.text.format.DateFormat.getTimeFormat(context).format(java.util.Date(previous.timestamp))
        val content = "MVR ${com.mybudget.app.data.Laari.format(amountLaari)} at $merchant"
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("Possible Repeat Payment")
            .setContentText(content)
            .setStyle(NotificationCompat.BigTextStyle().bigText("$content\nPrevious payment: $previousTime\nReason: $reason"))
            .setContentIntent(detailsPendingIntent)
            .setAutoCancel(true)
            .addAction(0, "VIEW DETAILS", detailsPendingIntent)
            .addAction(0, "SAVE TRANSACTION", savePendingIntent)
            .build()
        NotificationManagerCompat.from(context).notify(eventId.hashCode(), notification)
    }

    private fun showProcessingFailure(context: Context) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= 26 && manager.getNotificationChannel(CHANNEL_ID) == null) {
            manager.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, "Payment alerts", NotificationManager.IMPORTANCE_DEFAULT)
            )
        }
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) return
        NotificationManagerCompat.from(context).notify(
            PROCESSING_ERROR_ID,
            NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("Payment alert could not be completed")
                .setContentText("Review the payment and enter it manually if needed.")
                .setAutoCancel(true)
                .build()
        )
    }

    private fun TransactionEntity.toCandidate() = PaymentCandidate(
        amountLaari = amountLaari,
        merchantName = description,
        accountIdentifier = null,
        transactionType = kind,
        referenceNumber = referenceHash,
        timestamp = timestamp
    )

    companion object {
        const val ACTION_SAVE_TRANSACTION = "com.mybudget.app.action.SAVE_SMS_TRANSACTION"
        const val EXTRA_AMOUNT = "payment_amount_laari"
        const val EXTRA_MERCHANT = "payment_merchant"
        const val EXTRA_TIMESTAMP = "payment_timestamp"
        const val EXTRA_PREVIOUS_TIMESTAMP = "previous_payment_timestamp"
        const val EXTRA_REASON = "payment_reason"
        const val EXTRA_REFERENCE_HASH = "payment_reference_hash"
        const val EXTRA_EVENT_ID = "payment_event_id"
        const val EXTRA_NOTIFICATION_ID = "payment_notification_id"
        private const val CHANNEL_ID = "duplicate_payment_alerts"
        private const val PROCESSING_ERROR_ID = 0x4D5652
        private const val TAG = "DuplicateSmsReceiver"
    }
}
