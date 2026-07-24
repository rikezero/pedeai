package com.rikezero.pedeai.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rikezero.pedeai.domain.usecase.GetTotalSalesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import java.math.BigDecimal

class HomeViewModel(
    getTotalSalesUseCase: GetTotalSalesUseCase
) : ViewModel() {

    val totalSales: StateFlow<BigDecimal> = getTotalSalesUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), BigDecimal.ZERO)
}
