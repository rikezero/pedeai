package com.rikezero.pedeai.presentation.common

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

private val ptBrCurrencyFormat: NumberFormat by lazy {
    NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
}

fun BigDecimal.formatAsCurrency(): String = ptBrCurrencyFormat.format(this)
