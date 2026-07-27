package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.testing.FakeOrderRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

class GetOrdersUseCaseTest {

    @Test
    fun `emits the orders from the repository`() = runTest {
        val repository = FakeOrderRepository(
            initialOrders = listOf(
                Order(id = 1, customerName = "Maria", items = listOf(OrderItem("Caneta", 1, BigDecimal.ONE)))
            )
        )

        val orders = GetOrdersUseCase(repository)().first()

        assertEquals(1, orders.size)
        assertEquals("Maria", orders.first().customerName)
    }

    @Test
    fun `emits an empty list when there are no orders`() = runTest {
        val orders = GetOrdersUseCase(FakeOrderRepository())().first()

        assertTrue(orders.isEmpty())
    }
}
