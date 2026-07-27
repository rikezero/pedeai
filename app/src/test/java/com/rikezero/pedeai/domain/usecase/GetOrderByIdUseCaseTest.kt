package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.testing.FakeOrderRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.math.BigDecimal

class GetOrderByIdUseCaseTest {

    private val repository = FakeOrderRepository(
        initialOrders = listOf(
            Order(id = 1, customerName = "Maria", items = listOf(OrderItem("Pen", 1, BigDecimal.ONE))),
            Order(id = 2, customerName = "Joao", items = listOf(OrderItem("Bag", 1, BigDecimal.TEN)))
        )
    )

    @Test
    fun `returns the order matching the id`() = runTest {
        val result = GetOrderByIdUseCase(repository)(2).first()

        assertEquals("Joao", result?.customerName)
    }

    @Test
    fun `returns null when no order matches the id`() = runTest {
        val result = GetOrderByIdUseCase(repository)(99).first()

        assertNull(result)
    }
}
