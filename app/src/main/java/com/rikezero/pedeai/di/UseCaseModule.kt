package com.rikezero.pedeai.di

import com.rikezero.pedeai.domain.usecase.GetOrdersUseCase
import com.rikezero.pedeai.domain.usecase.GetTotalSalesUseCase
import com.rikezero.pedeai.domain.usecase.SaveOrderUseCase
import org.koin.dsl.module

val useCaseModule = module {
    factory { GetOrdersUseCase(get()) }
    factory { SaveOrderUseCase(get()) }
    factory { GetTotalSalesUseCase(get()) }
}
