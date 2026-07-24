package com.rikezero.pedeai.data.repository

import com.rikezero.pedeai.data.local.dao.OrderDao
import com.rikezero.pedeai.data.mapper.toDomain
import com.rikezero.pedeai.data.mapper.toEntity
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OrderRepositoryImpl(
    private val dao: OrderDao
) : OrderRepository {

    override fun observeOrders(): Flow<List<Order>> =
        dao.observeOrdersWithItems().map { list -> list.map { it.toDomain() } }

    override suspend fun saveOrder(order: Order) {
        val orderEntity = order.toEntity()
        val itemEntities = order.items.map { it.toEntity() }
        dao.insertOrderWithItems(orderEntity, itemEntities)
    }
}
