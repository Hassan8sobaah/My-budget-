package com.mybudget.app.feature.duplicate

data class PaymentCandidate(
    val amountLaari: Long,
    val merchantName: String?,
    val accountIdentifier: String?,
    val transactionType: String,
    val referenceNumber: String?,
    val timestamp: Long
)

object DuplicatePaymentDetector {
    fun isPossibleDuplicate(
        incoming: PaymentCandidate,
        existing: PaymentCandidate,
        windowMinutes: Int
    ): Boolean = matchReason(incoming, existing, windowMinutes) != null

    fun matchReason(
        incoming: PaymentCandidate,
        existing: PaymentCandidate,
        windowMinutes: Int
    ): String? {
        require(windowMinutes in listOf(5, 10, 15, 30))
        if (incoming.amountLaari <= 0 || incoming.amountLaari != existing.amountLaari) return null
        val difference = kotlin.math.abs(incoming.timestamp - existing.timestamp)
        if (difference > windowMinutes * 60_000L) return null
        if (incoming.transactionType != existing.transactionType) return null

        if (!incoming.accountIdentifier.isNullOrBlank() &&
            !existing.accountIdentifier.isNullOrBlank() &&
            incoming.accountIdentifier != existing.accountIdentifier
        ) return null

        val sameReference = !incoming.referenceNumber.isNullOrBlank() &&
            !existing.referenceNumber.isNullOrBlank() &&
            incoming.referenceNumber.trim().equals(existing.referenceNumber.trim(), ignoreCase = true)
        val referenceDiffers = !incoming.referenceNumber.isNullOrBlank() &&
            !existing.referenceNumber.isNullOrBlank() && !sameReference
        val merchantSimilarity = similarity(normalize(incoming.merchantName), normalize(existing.merchantName))
        val sameMerchant = merchantSimilarity >= 0.76

        return when {
            sameReference -> "The transaction reference matches."
            sameMerchant && referenceDiffers -> "The merchant and amount match, but the reference numbers differ."
            sameMerchant -> "The merchant and amount match within $windowMinutes minutes."
            else -> null
        }
    }

    private fun normalize(value: String?): String? =
        value?.trim()?.lowercase(java.util.Locale.ROOT)?.replace(Regex("[^a-z0-9]"), "")?.takeIf { it.isNotBlank() }

    private fun similarity(first: String?, second: String?): Double {
        if (first == null || second == null) return 0.0
        if (first == second) return 1.0
        val firstPairs = bigrams(first)
        val secondPairs = bigrams(second)
        if (firstPairs.isEmpty() || secondPairs.isEmpty()) return 0.0
        val overlap = firstPairs.intersect(secondPairs).size
        return 2.0 * overlap / (firstPairs.size + secondPairs.size)
    }

    private fun bigrams(value: String): Set<String> =
        value.windowed(size = 2, step = 1).toSet()
}
