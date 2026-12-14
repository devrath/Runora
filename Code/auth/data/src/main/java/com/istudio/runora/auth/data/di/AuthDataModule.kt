package com.istudio.runora.auth.data.di

import com.istudio.runora.auth.data.AuthRepositoryImpl
import com.istudio.runora.auth.data.EmailPatternValidator
import com.istudio.runora.auth.domain.AuthRepository
import com.istudio.runora.auth.domain.PatternValidator
import com.istudio.runora.auth.domain.UserDataValidator
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val authDataModule = module {
    single<PatternValidator> {
        EmailPatternValidator
    }
    singleOf(::UserDataValidator)
    singleOf(::AuthRepositoryImpl) { bind<AuthRepository>() }
}
