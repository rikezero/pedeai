package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.repository.OrderRepository

class SaveOrderUseCase(
    private val repository: OrderRepository
) {
    suspend operator fun invoke(order: Order) {
        require(order.customerName.isNotBlank()) { "Customer name must not be blank" }
        require(order.items.isNotEmpty()) { "Order must have at least one item" }
        repository.saveOrder(order)
    }
}
