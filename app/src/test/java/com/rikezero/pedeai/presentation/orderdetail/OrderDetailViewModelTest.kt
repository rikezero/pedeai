package com.rikezero.pedeai.presentation.orderdetail

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.domain.usecase.GetOrderByIdUseCase
import com.rikezero.pedeai.testing.FakeOrderRepository
import com.rikezero.pedeai.testing.MainDispatcherRule
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import java.math.BigDecimal

class OrderDetailViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = FakeOrderRepository(
        initialOrders = listOf(
            Order(id = 5, customerName = "Ana Maria", items = listOf(OrderItem("Caderno", 4, BigDecimal("39.90"))))
        )
    )

    @Test
    fun `exposes the order matching the id`() = runTest {
        val viewModel = OrderDetailViewModel(GetOrderByIdUseCase(repository), orderId = 5)

        val order = viewModel.order.first { it != null }

        assertEquals("Ana Maria", order?.customerName)
        assertEquals(BigDecimal("159.60"), order?.totalPrice)
    }

    @Test
    fun `stays null when the order does not exist`() {
        val viewModel = OrderDetailViewModel(GetOrderByIdUseCase(repository), orderId = 99)

        assertNull(viewModel.order.value)
    }
}
