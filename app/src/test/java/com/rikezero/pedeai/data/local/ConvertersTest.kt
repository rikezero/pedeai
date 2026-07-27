package com.rikezero.pedeai.data.local

import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

class ConvertersTest {

    private val converters = Converters()

    @Test
    fun `stores a decimal as plain text`() {
        assertEquals("39.90", converters.fromBigDecimal(BigDecimal("39.90")))
    }

    @Test
    fun `avoids scientific notation for large values`() {
        assertEquals("100000000", converters.fromBigDecimal(BigDecimal("1E+8")))
    }

    @Test
    fun `reads a decimal back from text`() {
        assertEquals(BigDecimal("12.34"), converters.toBigDecimal("12.34"))
    }

    @Test
    fun `round trip preserves scale`() {
        val original = BigDecimal("0.50")

        val restored = converters.toBigDecimal(converters.fromBigDecimal(original))

        assertEquals(original, restored)
        assertEquals(original.scale(), restored.scale())
    }
}
