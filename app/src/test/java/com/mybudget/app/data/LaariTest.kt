package com.mybudget.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LaariTest {
    @Test
    fun parsesMvrToIntegerLaari() {
        assertEquals(1380L, Laari.parseMvr("13.80"))
        assertEquals(1500L, Laari.parseMvr("15"))
        assertEquals(125L, Laari.parseMvr("1.25"))
        assertEquals(1L, Laari.parseMvr("0.01"))
    }

    @Test
    fun rejectsInvalidMoneyAndMoreThanTwoDecimals() {
        assertNull(Laari.parseMvr("12.345"))
        assertNull(Laari.parseMvr("-1.00"))
        assertNull(Laari.parseMvr("abc"))
        assertNull(Laari.parseMvr("92233720368547758.08"))
    }

    @Test
    fun formatsTwoDecimalMvr() {
        assertEquals("13.80", Laari.format(1380))
        assertEquals("-1.25", Laari.format(-125))
        assertEquals("-92,233,720,368,547,758.08", Laari.format(Long.MIN_VALUE))
    }
}
