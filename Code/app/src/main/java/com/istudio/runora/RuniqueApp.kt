package com.istudio.runora

import android.app.Application
import com.istudio.runora.auth.data.di.authDataModule
import com.istudio.runora.auth.presentation.di.authViewModelModule
import com.istudio.runora.core.data.di.coreDataModule
import com.istudio.runora.di.appModule
import com.istudio.runora.run.location.di.locationModule
import com.istudio.runora.run.presentation.di.runPresentationModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import timber.log.Timber

class RuniqueApp: Application() {

    val applicationScope = CoroutineScope(SupervisorJob())

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }

        startKoin {
            androidLogger()
            androidContext(this@RuniqueApp)
            modules(
                authDataModule,
                authViewModelModule,
                appModule,
                coreDataModule,
                runPresentationModule,
                locationModule
            )
        }
    }
}