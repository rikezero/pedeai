package com.rikezero.pedeai.presentation.orders

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.domain.usecase.GetOrdersUseCase
import com.rikezero.pedeai.testing.FakeOrderRepository
import com.rikezero.pedeai.testing.MainDispatcherRule
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import java.math.BigDecimal

class OrdersViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `starts with an empty list`() {
        val viewModel = OrdersViewModel(GetOrdersUseCase(FakeOrderRepository()))

        assertTrue(viewModel.orders.value.isEmpty())
    }

    @Test
    fun `exposes the orders coming from the repository`() = runTest {
        val repository = FakeOrderRepository(
            initialOrders = listOf(
                Order(id = 4, customerName = "Ana", items = listOf(OrderItem("Lapis", 2, BigDecimal("1.50"))))
            )
        )
        val viewModel = OrdersViewModel(GetOrdersUseCase(repository))

        val orders = viewModel.orders.first { it.isNotEmpty() }

        assertEquals(1, orders.size)
        assertEquals("Ana", orders.first().customerName)
    }
}
