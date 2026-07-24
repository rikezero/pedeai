package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.math.BigDecimal

private class FakeOrderRepository : OrderRepository {
    val savedOrders = mutableListOf<Order>()
    private val ordersFlow = MutableStateFlow<List<Order>>(emptyList())

    override fun observeOrders(): Flow<List<Order>> = ordersFlow

    override suspend fun saveOrder(order: Order) {
        savedOrders += order
        ordersFlow.value = savedOrders.toList()
    }
}

class SaveOrderUseCaseTest {

    private val repository = FakeOrderRepository()
    private val useCase = SaveOrderUseCase(repository)

    @Test
    fun `saves order when customer name and items are valid`() = runBlocking {
        val order = Order(
            customerName = "Maria",
            items = listOf(OrderItem(productName = "Pen", quantity = 1, unitPrice = BigDecimal.ONE))
        )

        useCase(order)

        assertEquals(1, repository.savedOrders.size)
    }

    @Test
    fun `throws when customer name is blank`() {
        val order = Order(
            customerName = " ",
            items = listOf(OrderItem(productName = "Pen", quantity = 1, unitPrice = BigDecimal.ONE))
        )

        assertThrows(IllegalArgumentException::class.java) {
            runBlocking { useCase(order) }
        }
    }

    @Test
    fun `throws when order has no items`() {
        val order = Order(customerName = "Maria", items = emptyList())

        assertThrows(IllegalArgumentException::class.java) {
            runBlocking { useCase(order) }
        }
    }
}
