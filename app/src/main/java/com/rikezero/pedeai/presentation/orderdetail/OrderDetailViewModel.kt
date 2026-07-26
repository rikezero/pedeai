package com.rikezero.pedeai.presentation.orderdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rikezero.pedeai.domain.model.Order
import com.rikezero.pedeai.domain.usecase.GetOrderByIdUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class OrderDetailViewModel(
    getOrderByIdUseCase: GetOrderByIdUseCase,
    orderId: Long
) : ViewModel() {

    val order: StateFlow<Order?> = getOrderByIdUseCase(orderId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
