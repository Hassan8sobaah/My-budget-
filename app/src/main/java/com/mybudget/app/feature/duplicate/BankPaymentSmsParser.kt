package com.mybudget.app.feature.duplicate

import com.mybudget.app.data.Laari
import java.security.MessageDigest
import java.util.Locale

data class ParsedBankPayment(
    val amountLaari: Long,
    val merchant: String?,
    val referenceHash: String?,
    val accountIdentifier: String?
)

object BankPaymentSmsParser {
    private val prefixedAmount = Regex("""(?i)\b(?:MVR|RF)\s*([0-9][0-9,]*(?:\.[0-9]{1,2})?)(?![\d.,])""")
    private val suffixedAmount = Regex("""(?i)\b([0-9][0-9,]*(?:\.[0-9]{1,2})?)(?![\d.,])\s*(?:MVR|RF)\b""")
    private val paymentCue = Regex("""(?i)\b(purchase|debit(?:ed)?|spent|payment|paid|transaction|withdraw(?:al|n)?)\b""")
    private val nonExpenseCue = Regex("""(?i)\b(credited|credit|received|refund|deposit|reversal)\b""")
    private val merchantCue = Regex("""(?i)\b(?:at|to|merchant)\s+([^,\n;|]+)""")
    private val referenceCue = Regex("""(?i)\b(?:ref(?:erence)?|txn|transaction)\s*[:#-]?\s*([A-Z0-9-]{4,})\b""")
    private val accountCue = Regex("""(?i)\b(?:card|account)\D{0,16}(?:ending|xx|[*x]{2,})?\D{0,8}(\d{4})\b""")

    fun parse(body: String): ParsedBankPayment? {
        if (body.length > 2000 || !paymentCue.containsMatchIn(body) || nonExpenseCue.containsMatchIn(body)) return null
        val amountText = prefixedAmount.find(body)?.groupValues?.get(1)
            ?: suffixedAmount.find(body)?.groupValues?.get(1)
            ?: return null
        val amountLaari = Laari.parseMvr(amountText.replace(",", ""))?.takeIf { it > 0 } ?: return null
        val merchant = merchantCue.find(body)?.groupValues?.get(1)
            ?.trim()
            ?.take(80)
            ?.takeIf { it.isNotBlank() }
        val reference = referenceCue.find(body)?.groupValues?.get(1)
        val accountSuffix = accountCue.find(body)?.groupValues?.get(1)
        return ParsedBankPayment(
            amountLaari = amountLaari,
            merchant = merchant,
            referenceHash = reference?.let(::hash),
            accountIdentifier = accountSuffix?.let(::hash)
        )
    }

    fun hash(value: String): String {
        val normalized = value.trim().lowercase(Locale.ROOT)
        require(normalized.isNotBlank())
        val digest = MessageDigest.getInstance("SHA-256").digest(normalized.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { byte -> "%02x".format(byte) }
    }
}
