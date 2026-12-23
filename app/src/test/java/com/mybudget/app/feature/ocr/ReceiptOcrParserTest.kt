package com.mybudget.app.feature.ocr

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ReceiptOcrParserTest {
    @Test
    fun extractsExplicitReceiptFieldsAndLineItems() {
        val parsed = ReceiptOcrParser.parse(
            """
            ISLAND MART
            15/02/2026
            2 x Rice 25.50
            Subtotal 25.50
            GST 1.28
            Total MVR 26.78
            """.trimIndent()
        )

        assertEquals("ISLAND MART", parsed.merchant)
        assertEquals(2550L, parsed.subtotalLaari)
        assertEquals(128L, parsed.taxLaari)
        assertEquals(2678L, parsed.totalLaari)
        assertTrue(parsed.taxUncertain)
        assertNull(parsed.taxRatePercent)
        assertEquals(2000L, parsed.items.single().quantityMilli)
    }

    @Test
    fun leavesTaxUncertainInsteadOfGuessing() {
        val parsed = ReceiptOcrParser.parse("Corner Shop\nBread 15.00\nTotal 15.00")

        assertTrue(parsed.taxUncertain)
        assertNull(parsed.taxLaari)
    }

    @Test
    fun extractsTimeUnitPricesAndExplicitTaxRateWithoutDoubleCounting() {
        val parsed = ReceiptOcrParser.parse(
            """
            ISLAND MART
            15/02/2026 14:25
            2 x Rice 5.00 10.00
            Bread 15.00
            Subtotal 25.00
            GST 8% 2.00
            Total MVR 27.00
            """.trimIndent()
        )

        assertEquals(2, parsed.items.size)
        assertEquals(500L, parsed.items.first().unitPriceLaari)
        assertEquals(1000L, parsed.items.first().totalLaari)
        assertEquals(200L, parsed.taxLaari)
        assertEquals("8", parsed.taxRatePercent)
        assertEquals(2700L, parsed.totalLaari)
        assertEquals(2700L, parsed.calculatedTotalLaari)
        assertEquals(true, parsed.totalsMatch)
        assertFalse(parsed.taxUncertain)
        assertTrue(parsed.dateMillis != null)
    }

    @Test
    fun flagsPrintedTotalMismatchAndDoesNotGuessRateFromTaxAmount() {
        val parsed = ReceiptOcrParser.parse(
            """
            CORNER SHOP
            15/02/2026
            2 x Rice 5.00 10.00
            Subtotal 10.00
            GST 0.80
            Total 10.50
            """.trimIndent()
        )

        assertEquals(80L, parsed.taxLaari)
        assertNull(parsed.taxRatePercent)
        assertEquals(false, parsed.totalsMatch)
        assertTrue(parsed.taxUncertain)
        assertTrue(parsed.warnings.contains("totals-do-not-match"))
    }
}
