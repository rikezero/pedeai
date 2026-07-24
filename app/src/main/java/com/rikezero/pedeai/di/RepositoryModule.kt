package com.rikezero.pedeai.di

import com.rikezero.pedeai.data.repository.OrderRepositoryImpl
import com.rikezero.pedeai.domain.repository.OrderRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<OrderRepository> { OrderRepositoryImpl(get()) }
}
