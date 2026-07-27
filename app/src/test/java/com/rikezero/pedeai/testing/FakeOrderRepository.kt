package com.rikezero.pedeai.testing

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/** In-memory [OrderRepository] so ViewModels can be unit-tested without Room. */
class FakeOrderRepository(initialOrders: List<Order> = emptyList()) : OrderRepository {

    private val ordersFlow = MutableStateFlow(initialOrders)
    val savedOrders = mutableListOf<Order>()

    override fun observeOrders(): Flow<List<Order>> = ordersFlow

    override suspend fun saveOrder(order: Order) {
        savedOrders += order
        val nextId = (ordersFlow.value.maxOfOrNull { it.id } ?: 0) + 1
        ordersFlow.value = ordersFlow.value + order.copy(id = nextId)
    }
}
