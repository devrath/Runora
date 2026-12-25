package com.istudio.runora.run.location.di

import com.istudio.runora.run.domain.LocationObserver
import com.istudio.runora.run.location.AndroidLocationObserver
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val locationModule = module {
    singleOf(::AndroidLocationObserver).bind<LocationObserver>()
}