package com.rikezero.pedeai.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rikezero.pedeai.domain.usecase.GetOrdersUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.math.BigDecimal

data class HomeUiState(
    val totalSales: BigDecimal = BigDecimal.ZERO,
    val orderCount: Int = 0
)

class HomeViewModel(
    getOrdersUseCase: GetOrdersUseCase
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = getOrdersUseCase()
        .map { orders ->
            HomeUiState(
                totalSales = orders.fold(BigDecimal.ZERO) { acc, order -> acc + order.totalPrice },
                orderCount = orders.size
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
}
