package com.istudio.runora.run.presentation.di

import com.istudio.runora.run.domain.RunningTracker
import com.istudio.runora.run.presentation.active_run.ActiveRunViewModel
import com.istudio.runora.run.presentation.run_overview.RunOverviewViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val runPresentationModule = module {
    singleOf(::RunningTracker)
    viewModelOf(::RunOverviewViewModel)
    viewModelOf(::ActiveRunViewModel)
}