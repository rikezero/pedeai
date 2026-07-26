package com.rikezero.pedeai.presentation.neworder

import java.math.BigDecimal

/**
 * Parsing, masking and validation rules for the new-order item form.
 * Pure Kotlin, no Android/Compose dependency, so the branching logic is unit-testable in isolation.
 */
object ItemFormRules {

    /** Keeps only digits from raw text field input — the money mask ignores everything else typed. */
    fun extractDigits(rawInput: String): String = rawInput.filter { it.isDigit() }

    /**
     * Interprets a digit string as cents and converts it to a decimal amount,
     * e.g. "3" -> 0.03, "399" -> 3.99, "3990" -> 39.90. Blank/non-numeric input is treated as zero.
     */
    fun centsToAmount(digits: String): BigDecimal {
        val cents = digits.toLongOrNull() ?: 0L
        return BigDecimal(cents).movePointLeft(2)
    }

    /** Parses raw quantity text into a valid positive quantity, or null if blank/invalid/non-positive. */
    fun parseQuantity(raw: String): Int? = raw.toIntOrNull()?.takeIf { it > 0 }

    /** A unit price parsed from mask digits is valid only when greater than zero. */
    fun validUnitPrice(digits: String): BigDecimal? = centsToAmount(digits).takeIf { it > BigDecimal.ZERO }
}
