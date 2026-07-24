package com.rikezero.pedeai.di

import androidx.room.Room
import com.rikezero.pedeai.data.local.database.AppDatabase
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(get(), AppDatabase::class.java, "pedeai.db").build()
    }
    single { get<AppDatabase>().orderDao() }
}
