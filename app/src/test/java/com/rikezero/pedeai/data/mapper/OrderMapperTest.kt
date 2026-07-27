package com.rikezero.pedeai.data.mapper

import com.rikezero.pedeai.data.local.entity.OrderEntity
import com.rikezero.pedeai.data.local.entity.OrderItemEntity
import com.rikezero.pedeai.data.local.entity.OrderWithItems
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

class OrderMapperTest {

    @Test
    fun `maps an entity with items to the domain model`() {
        val relation = OrderWithItems(
            order = OrderEntity(id = 7, customerName = "Ana"),
            items = listOf(
                OrderItemEntity(id = 1, orderId = 7, productName = "Caneta", quantity = 3, unitPrice = BigDecimal("2.50"))
            )
        )

        val order = relation.toDomain()

        assertEquals(7L, order.id)
        assertEquals("Ana", order.customerName)
        assertEquals(1, order.items.size)
        assertEquals("Caneta", order.items.first().productName)
        assertEquals(BigDecimal("7.50"), order.totalPrice)
    }

    @Test
    fun `maps an entity without items to an empty domain order`() {
        val relation = OrderWithItems(order = OrderEntity(id = 1, customerName = "Joao"), items = emptyList())

        val order = relation.toDomain()

        assertTrue(order.items.isEmpty())
        assertEquals(BigDecimal.ZERO, order.totalPrice)
    }

    @Test
    fun `maps a domain order to its entity`() {
        val order = Order(id = 2, customerName = "Maria", items = emptyList())

        val entity = order.toEntity()

        assertEquals(2L, entity.id)
        assertEquals("Maria", entity.customerName)
    }

    @Test
    fun `maps a domain item to an entity carrying the parent order id`() {
        val item = OrderItem(productName = "Caderno", quantity = 2, unitPrice = BigDecimal("10.00"))

        val entity = item.toEntity(orderId = 9)

        assertEquals(9L, entity.orderId)
        assertEquals("Caderno", entity.productName)
        assertEquals(2, entity.quantity)
        assertEquals(BigDecimal("10.00"), entity.unitPrice)
    }

    @Test
    fun `item entity defaults to an unassigned parent order id`() {
        val entity = OrderItem("Lapis", 1, BigDecimal.ONE).toEntity()

        assertEquals(0L, entity.orderId)
    }
}
