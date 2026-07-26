package com.rikezero.pedeai.presentation.neworder

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.math.BigDecimal

class ItemFormRulesTest {

    // --- extractDigits ---

    @Test
    fun `extractDigits keeps only digit characters`() {
        assertEquals("3990", ItemFormRules.extractDigits("R$ 39,90"))
    }

    @Test
    fun `extractDigits strips letters and accented characters`() {
        assertEquals("12", ItemFormRules.extractDigits("são 1 dois2"))
    }

    @Test
    fun `extractDigits returns empty string when input has no digits`() {
        assertEquals("", ItemFormRules.extractDigits("abc,.-"))
    }

    // --- centsToAmount: mask progression as the user types digit by digit ---

    @Test
    fun `centsToAmount mask progression matches typing digits one by one`() {
        assertEquals(BigDecimal("0.03"), ItemFormRules.centsToAmount("3"))
        assertEquals(BigDecimal("0.39"), ItemFormRules.centsToAmount("39"))
        assertEquals(BigDecimal("3.99"), ItemFormRules.centsToAmount("399"))
        assertEquals(BigDecimal("39.90"), ItemFormRules.centsToAmount("3990"))
    }

    @Test
    fun `centsToAmount treats leading zero digits correctly`() {
        assertEquals(BigDecimal("0.05"), ItemFormRules.centsToAmount("005"))
    }

    @Test
    fun `centsToAmount returns zero for blank digits`() {
        assertEquals(BigDecimal("0.00"), ItemFormRules.centsToAmount(""))
    }

    @Test
    fun `centsToAmount returns zero for non-numeric input`() {
        assertEquals(BigDecimal("0.00"), ItemFormRules.centsToAmount("abc"))
    }

    @Test
    fun `centsToAmount handles large values with thousands`() {
        assertEquals(BigDecimal("10023.21"), ItemFormRules.centsToAmount("1002321"))
    }

    // --- parseQuantity ---

    @Test
    fun `parseQuantity accepts a positive integer`() {
        assertEquals(5, ItemFormRules.parseQuantity("5"))
    }

    @Test
    fun `parseQuantity rejects zero`() {
        assertNull(ItemFormRules.parseQuantity("0"))
    }

    @Test
    fun `parseQuantity rejects negative numbers`() {
        assertNull(ItemFormRules.parseQuantity("-3"))
    }

    @Test
    fun `parseQuantity rejects blank input`() {
        assertNull(ItemFormRules.parseQuantity(""))
    }

    @Test
    fun `parseQuantity rejects non-numeric input`() {
        assertNull(ItemFormRules.parseQuantity("abc"))
    }

    @Test
    fun `parseQuantity rejects decimal input`() {
        assertNull(ItemFormRules.parseQuantity("1.5"))
    }

    // --- validUnitPrice ---

    @Test
    fun `validUnitPrice accepts a positive amount`() {
        assertEquals(BigDecimal("39.90"), ItemFormRules.validUnitPrice("3990"))
    }

    @Test
    fun `validUnitPrice rejects zero`() {
        assertNull(ItemFormRules.validUnitPrice("0"))
    }

    @Test
    fun `validUnitPrice rejects blank digits`() {
        assertNull(ItemFormRules.validUnitPrice(""))
    }
}
