package com.rikezero.pedeai.presentation.common

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

private val ptBrCurrencyFormat: NumberFormat by lazy {
    NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
}

private val ptBrDecimalFormat: NumberFormat by lazy {
    NumberFormat.getNumberInstance(Locale("pt", "BR")).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }
}

fun BigDecimal.formatAsCurrency(): String = ptBrCurrencyFormat.format(this)

/** No currency symbol — for masked money input fields where the symbol is implied by the label. */
fun BigDecimal.formatAsDecimalInput(): String = ptBrDecimalFormat.format(this)
