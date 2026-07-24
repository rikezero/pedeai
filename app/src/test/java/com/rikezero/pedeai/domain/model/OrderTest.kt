package com.rikezero.pedeai.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

class OrderTest {

    @Test
    fun `item totalPrice multiplies quantity by unitPrice`() {
        val item = OrderItem(productName = "Pen", quantity = 3, unitPrice = BigDecimal("2.50"))

        assertEquals(BigDecimal("7.50"), item.totalPrice)
    }

    @Test
    fun `order totalPrice sums totalPrice of all items`() {
        val order = Order(
            customerName = "Maria",
            items = listOf(
                OrderItem(productName = "Pen", quantity = 3, unitPrice = BigDecimal("2.50")),
                OrderItem(productName = "Notebook", quantity = 2, unitPrice = BigDecimal("10.00"))
            )
        )

        assertEquals(BigDecimal("27.50"), order.totalPrice)
    }

    @Test
    fun `order totalQuantity sums quantity of all items`() {
        val order = Order(
            customerName = "Maria",
            items = listOf(
                OrderItem(productName = "Pen", quantity = 3, unitPrice = BigDecimal("2.50")),
                OrderItem(productName = "Notebook", quantity = 2, unitPrice = BigDecimal("10.00"))
            )
        )

        assertEquals(5, order.totalQuantity)
    }

    @Test
    fun `order with no items has zero totalPrice`() {
        val order = Order(customerName = "Maria", items = emptyList())

        assertEquals(BigDecimal.ZERO, order.totalPrice)
    }
}
