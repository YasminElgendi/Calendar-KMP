package com.luciq.calendar

import android.app.Application
import ai.luciq.kmp.modules.LuciqConfiguration

class LuciqApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val configuration = LuciqConfiguration(
            androidApplication = this,
            token = LuciqDefaults.APP_TOKEN,
            invocationEvents = LuciqDefaults.invocationEvents,
            logLevel = LuciqDefaults.logLevel,
            appVariant = LuciqDefaults.appVariant
        )
        initializeLuciq(configuration)
    }
}
