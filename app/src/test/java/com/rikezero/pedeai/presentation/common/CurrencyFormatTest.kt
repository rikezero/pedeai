package com.rikezero.pedeai.presentation.common

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

/** pt-BR currency output separates symbol and digits with a non-breaking space. */
private fun String.withPlainSpaces() = replace(' ', ' ')

class CurrencyFormatTest {

    @Test
    fun `formats a value as brazilian currency`() {
        assertEquals("R$ 39,90", BigDecimal("39.90").formatAsCurrency().withPlainSpaces())
    }

    @Test
    fun `groups thousands in currency output`() {
        assertEquals("R$ 10.023,21", BigDecimal("10023.21").formatAsCurrency().withPlainSpaces())
    }

    @Test
    fun `formats zero as currency`() {
        assertEquals("R$ 0,00", BigDecimal.ZERO.formatAsCurrency().withPlainSpaces())
    }

    @Test
    fun `decimal input format omits the currency symbol`() {
        val formatted = BigDecimal("39.90").formatAsDecimalInput()

        assertEquals("39,90", formatted)
        assertTrue(formatted.none { it == 'R' || it == '$' })
    }

    @Test
    fun `decimal input format always shows two fraction digits`() {
        assertEquals("5,00", BigDecimal("5").formatAsDecimalInput())
        assertEquals("0,07", BigDecimal("0.07").formatAsDecimalInput())
    }

    @Test
    fun `decimal input format groups thousands`() {
        assertEquals("10.023,21", BigDecimal("10023.21").formatAsDecimalInput())
    }
}
