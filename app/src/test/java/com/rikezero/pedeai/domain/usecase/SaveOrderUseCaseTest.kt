package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.testing.FakeOrderRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.math.BigDecimal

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
