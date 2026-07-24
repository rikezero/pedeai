package com.rikezero.pedeai.domain.model

import java.math.BigDecimal

data class Order(
    val id: Long = 0,
    val customerName: String,
    val items: List<OrderItem>
) {
    val totalQuantity: Int
        get() = items.sumOf { it.quantity }

    val totalPrice: BigDecimal
        get() = items.fold(BigDecimal.ZERO) { acc, item -> acc + item.totalPrice }
}
