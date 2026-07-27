package com.rikezero.pedeai.presentation.home

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem
import com.rikezero.pedeai.domain.usecase.GetOrdersUseCase
import com.rikezero.pedeai.testing.FakeOrderRepository
import com.rikezero.pedeai.testing.MainDispatcherRule
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import java.math.BigDecimal

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `starts with zero total and no orders`() {
        val viewModel = HomeViewModel(GetOrdersUseCase(FakeOrderRepository()))

        val state = viewModel.uiState.value
        assertEquals(BigDecimal.ZERO, state.totalSales)
        assertEquals(0, state.orderCount)
    }

    @Test
    fun `sums the total of every order and counts them`() = runTest {
        val repository = FakeOrderRepository(
            initialOrders = listOf(
                Order(id = 1, customerName = "Maria", items = listOf(OrderItem("Caneta", 3, BigDecimal("2.50")))),
                Order(id = 2, customerName = "Joao", items = listOf(OrderItem("Mochila", 1, BigDecimal("89.90"))))
            )
        )
        val viewModel = HomeViewModel(GetOrdersUseCase(repository))

        val state = viewModel.uiState.first { it.orderCount > 0 }

        assertEquals(BigDecimal("97.40"), state.totalSales)
        assertEquals(2, state.orderCount)
    }

    @Test
    fun `reacts to a newly saved order`() = runTest {
        val repository = FakeOrderRepository()
        val viewModel = HomeViewModel(GetOrdersUseCase(repository))

        repository.saveOrder(
            Order(customerName = "Ana", items = listOf(OrderItem("Lapis", 2, BigDecimal("1.50"))))
        )

        val state = viewModel.uiState.first { it.orderCount > 0 }
        assertEquals(BigDecimal("3.00"), state.totalSales)
        assertEquals(1, state.orderCount)
    }
}
