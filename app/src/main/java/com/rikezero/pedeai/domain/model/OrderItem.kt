package com.rikezero.pedeai.domain.model

import java.math.BigDecimal

data class OrderItem(
    val productName: String,
    val quantity: Int,
    val unitPrice: BigDecimal
) {
    val totalPrice: BigDecimal
        get() = unitPrice.multiply(BigDecimal(quantity))
}
