package com.rikezero.pedeai.presentation.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.usecase.GetOrdersUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class OrdersViewModel(
    getOrdersUseCase: GetOrdersUseCase
) : ViewModel() {

    val orders: StateFlow<List<Order>> = getOrdersUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
