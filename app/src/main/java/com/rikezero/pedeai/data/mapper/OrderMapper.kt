package com.rikezero.pedeai.data.mapper

import com.rikezero.pedeai.data.local.entity.OrderEntity
import com.rikezero.pedeai.data.local.entity.OrderItemEntity
import com.rikezero.pedeai.data.local.entity.OrderWithItems
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.model.OrderItem

fun OrderWithItems.toDomain(): Order = Order(
    id = order.id,
    customerName = order.customerName,
    items = items.map { it.toDomain() }
)

fun OrderItemEntity.toDomain(): OrderItem = OrderItem(
    productName = productName,
    quantity = quantity,
    unitPrice = unitPrice
)

fun Order.toEntity(): OrderEntity = OrderEntity(id = id, customerName = customerName)

fun OrderItem.toEntity(orderId: Long = 0): OrderItemEntity = OrderItemEntity(
    orderId = orderId,
    productName = productName,
    quantity = quantity,
    unitPrice = unitPrice
)
