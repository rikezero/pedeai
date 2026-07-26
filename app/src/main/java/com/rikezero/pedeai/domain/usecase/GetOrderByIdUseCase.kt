package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetOrderByIdUseCase(
    private val repository: OrderRepository
) {
    operator fun invoke(orderId: Long): Flow<Order?> =
        repository.observeOrders().map { orders -> orders.firstOrNull { it.id == orderId } }
}
