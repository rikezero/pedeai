package com.rikezero.pedeai.presentation

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/** In-memory [OrderRepository] test double — lets UI tests build real ViewModels without Koin or Room. */
class FakeOrderRepository(initialOrders: List<Order> = emptyList()) : OrderRepository {

    private val ordersFlow = MutableStateFlow(initialOrders)

    override fun observeOrders(): Flow<List<Order>> = ordersFlow

    override suspend fun saveOrder(order: Order) {
        val nextId = (ordersFlow.value.maxOfOrNull { it.id } ?: 0) + 1
        ordersFlow.value = ordersFlow.value + order.copy(id = nextId)
    }
}
