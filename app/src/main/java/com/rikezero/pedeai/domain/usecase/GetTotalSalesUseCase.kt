package com.rikezero.pedeai.domain.usecase

import com.rikezero.pedeai.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal

class GetTotalSalesUseCase(
    private val repository: OrderRepository
) {
    operator fun invoke(): Flow<BigDecimal> = repository.observeOrders()
        .map { orders -> orders.fold(BigDecimal.ZERO) { acc, order -> acc + order.totalPrice } }
}
