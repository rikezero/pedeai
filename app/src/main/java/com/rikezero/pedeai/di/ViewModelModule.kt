package com.rikezero.pedeai.di

import com.rikezero.pedeai.presentation.home.HomeViewModel
import com.rikezero.pedeai.presentation.neworder.NewOrderViewModel
import com.rikezero.pedeai.presentation.orderdetail.OrderDetailViewModel
import com.rikezero.pedeai.presentation.orders.OrdersViewModel
import com.rikezero.pedeai.presentation.theme.ThemeViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { HomeViewModel(get()) }
    viewModel { NewOrderViewModel(get()) }
    viewModel { OrdersViewModel(get()) }
    viewModel { (orderId: Long) -> OrderDetailViewModel(get(), orderId) }
    viewModel { ThemeViewModel(get()) }
}
