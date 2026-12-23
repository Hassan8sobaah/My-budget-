package com.mybudget.app.feature.duplicate

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DuplicatePaymentDetectorTest {
    private val existing = PaymentCandidate(
        amountLaari = 12500,
        merchantName = "Island Mart",
        accountIdentifier = "card-1",
        transactionType = "CARD_PURCHASE",
        referenceNumber = "REF-100",
        timestamp = 1_000_000L
    )

    @Test
    fun identifiesSimilarMerchantEvenWhenReferenceDiffers() {
        val incoming = existing.copy(
            merchantName = "Island Mart Store",
            referenceNumber = "REF-101",
            timestamp = existing.timestamp + 5 * 60_000L
        )

        assertTrue(DuplicatePaymentDetector.isPossibleDuplicate(incoming, existing, 10))
        assertEquals(
            "The merchant and amount match, but the reference numbers differ.",
            DuplicatePaymentDetector.matchReason(incoming, existing, 10)
        )
    }

    @Test
    fun rejectsMismatchedAmountTypeAccountAndTime() {
        assertFalse(DuplicatePaymentDetector.isPossibleDuplicate(existing.copy(amountLaari = 12501), existing, 10))
        assertFalse(DuplicatePaymentDetector.isPossibleDuplicate(existing.copy(transactionType = "TRANSFER"), existing, 10))
        assertFalse(DuplicatePaymentDetector.isPossibleDuplicate(existing.copy(accountIdentifier = "card-2"), existing, 10))
        assertFalse(DuplicatePaymentDetector.isPossibleDuplicate(existing.copy(timestamp = existing.timestamp + 11 * 60_000L), existing, 10))
    }

    @Test
    fun acceptsMatchingReferenceButRequiresAnAllowedWindow() {
        val incoming = existing.copy(merchantName = "Different Merchant", timestamp = existing.timestamp + 5 * 60_000L)
        assertTrue(DuplicatePaymentDetector.isPossibleDuplicate(incoming, existing, 10))
        assertFalse(DuplicatePaymentDetector.isPossibleDuplicate(incoming.copy(timestamp = incoming.timestamp + 1), existing, 5))
    }
}
