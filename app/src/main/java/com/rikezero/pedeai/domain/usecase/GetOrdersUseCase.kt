package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow

class GetOrdersUseCase(
    private val repository: OrderRepository
) {
    operator fun invoke(): Flow<List<Order>> = repository.observeOrders()
}
