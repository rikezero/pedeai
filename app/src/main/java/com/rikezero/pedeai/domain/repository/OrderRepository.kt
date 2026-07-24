package com.rikezero.pedeai.domain.repository

import com.rikezero.pedeai.domain.model.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun observeOrders(): Flow<List<Order>>
    suspend fun saveOrder(order: Order)
}
