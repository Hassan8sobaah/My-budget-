package com.mybudget.app.feature.duplicate

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BankPaymentSmsParserTest {
    @Test
    fun parsesPaymentDetailsAndHashesReferences() {
        val parsed = BankPaymentSmsParser.parse(
            "Card purchase MVR 125.00 at Island Mart, ref TXN-123456, card ending 4321"
        )!!

        assertEquals(12500L, parsed.amountLaari)
        assertEquals("Island Mart", parsed.merchant)
        assertNotEquals("TXN-123456", parsed.referenceHash)
        assertEquals(BankPaymentSmsParser.hash("TXN-123456"), parsed.referenceHash)
        assertNotEquals("4321", parsed.accountIdentifier)
    }

    @Test
    fun ignoresMessagesThatAreNotSupportedOutflowPayments() {
        assertNull(BankPaymentSmsParser.parse("Your account was credited MVR 125.00"))
        assertNull(BankPaymentSmsParser.parse("Your OTP is 123456"))
        assertNull(BankPaymentSmsParser.parse("Purchase MVR 1,000.999 at Shop"))
    }
}
