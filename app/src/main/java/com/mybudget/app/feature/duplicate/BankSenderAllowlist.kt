package com.mybudget.app.feature.duplicate

import android.content.Context

object BankSenderAllowlist {
    private const val PREFERENCES = "my_budget_preferences"
    private const val KEY_HASHES = "duplicate_sms_sender_hashes"

    fun isAllowed(context: Context, sender: String): Boolean {
        val hashes = context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
            .getStringSet(KEY_HASHES, emptySet())
            .orEmpty()
        return BankPaymentSmsParser.hash(sender) in hashes
    }

    fun add(context: Context, sender: String) {
        val normalized = sender.trim()
        require(normalized.isNotBlank()) { "Enter the bank SMS sender ID." }
        val preferences = context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
        val hashes = preferences.getStringSet(KEY_HASHES, emptySet()).orEmpty().toMutableSet()
        hashes.add(BankPaymentSmsParser.hash(normalized))
        preferences.edit().putStringSet(KEY_HASHES, hashes).apply()
    }

    fun count(context: Context): Int =
        context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
            .getStringSet(KEY_HASHES, emptySet())
            .orEmpty()
            .size
}
