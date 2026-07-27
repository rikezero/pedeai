package com.rikezero.pedeai.data.repository

import com.rikezero.pedeai.data.local.dao.OrderDao
import com.rikezero.pedeai.data.local.entity.OrderEntity
import com.rikezero.pedeai.data.local.entity.OrderItemEntity
import com.rikezero.pedeai.data.local.entity.OrderWithItems
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

/** Mimics Room's generated DAO: assigns ids on insert and re-emits the stored rows. */
private class FakeOrderDao(initial: List<OrderWithItems> = emptyList()) : OrderDao {

    private val rows = MutableStateFlow(initial)
    private var nextOrderId = 1L

    override suspend fun insertOrder(order: OrderEntity): Long {
        val id = nextOrderId++
        rows.value = rows.value + OrderWithItems(order.copy(id = id), emptyList())
        return id
    }

    override suspend fun insertItems(items: List<OrderItemEntity>) {
        rows.value = rows.value.map { row ->
            val matching = items.filter { it.orderId == row.order.id }
            if (matching.isEmpty()) row else row.copy(items = row.items + matching)
        }
    }

    override fun observeOrdersWithItems(): Flow<List<OrderWithItems>> = rows
}

class OrderRepositoryImplTest {

    @Test
    fun `observeOrders maps stored rows to domain orders`() = runTest {
        val dao = FakeOrderDao(
            initial = listOf(
                OrderWithItems(
                    order = OrderEntity(id = 1, customerName = "Ana"),
                    items = listOf(
                        OrderItemEntity(id = 1, orderId = 1, productName = "Caneta", quantity = 2, unitPrice = BigDecimal("2.50"))
                    )
                )
            )
        )
        val repository = OrderRepositoryImpl(dao)

        val orders = repository.observeOrders().first()

        assertEquals(1, orders.size)
        assertEquals("Ana", orders.first().customerName)
        assertEquals(BigDecimal("5.00"), orders.first().totalPrice)
    }

    @Test
    fun `observeOrders emits an empty list when there is nothing stored`() = runTest {
        val repository = OrderRepositoryImpl(FakeOrderDao())

        assertEquals(emptyList<Order>(), repository.observeOrders().first())
    }

    @Test
    fun `saveOrder persists the order with its items attached`() = runTest {
        val repository = OrderRepositoryImpl(FakeOrderDao())

        repository.saveOrder(
            Order(
                customerName = "Maria",
                items = listOf(
                    OrderItem("Caneta", 3, BigDecimal("2.50")),
                    OrderItem("Caderno", 2, BigDecimal("10.00"))
                )
            )
        )

        val stored = repository.observeOrders().first()
        assertEquals(1, stored.size)
        assertEquals("Maria", stored.first().customerName)
        assertEquals(2, stored.first().items.size)
        assertEquals(BigDecimal("27.50"), stored.first().totalPrice)
    }
}
