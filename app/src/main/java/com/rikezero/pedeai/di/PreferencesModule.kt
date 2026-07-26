package com.rikezero.pedeai.di

import com.rikezero.pedeai.data.local.ThemePreferences
import org.koin.dsl.module

val preferencesModule = module {
    single { ThemePreferences(get()) }
}
