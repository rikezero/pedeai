package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.math.BigDecimal

private class StubOrderRepository(orders: List<Order>) : OrderRepository {
    private val ordersFlow = MutableStateFlow(orders)
    override fun observeOrders(): Flow<List<Order>> = ordersFlow
    override suspend fun saveOrder(order: Order) = error("not used in this test")
}

class GetOrderByIdUseCaseTest {

    private val orders = listOf(
        Order(id = 1, customerName = "Maria", items = listOf(OrderItem("Pen", 1, BigDecimal.ONE))),
        Order(id = 2, customerName = "Joao", items = listOf(OrderItem("Bag", 1, BigDecimal.TEN)))
    )

    @Test
    fun `returns the order matching the id`() = runBlocking {
        val useCase = GetOrderByIdUseCase(StubOrderRepository(orders))

        val result = useCase(2).first()

        assertEquals("Joao", result?.customerName)
    }

    @Test
    fun `returns null when no order matches the id`() = runBlocking {
        val useCase = GetOrderByIdUseCase(StubOrderRepository(orders))

        val result = useCase(99).first()

        assertNull(result)
    }
}
