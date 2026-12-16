package com.istudio.runora.core.data.di

import com.istudio.runora.core.data.auth.EncryptedSessionStorage
import com.istudio.runora.core.data.networking.HttpClientFactory
import com.istudio.runora.core.domain.SessionStorage
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val coreDataModule = module {
    single {
        HttpClientFactory(get()).build()
    }
    singleOf(::EncryptedSessionStorage).bind<SessionStorage>()
}