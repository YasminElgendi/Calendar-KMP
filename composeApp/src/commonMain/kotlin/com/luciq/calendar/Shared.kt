package com.luciq.calendar

import ai.luciq.kmp.modules.LuciqConfiguration
import ai.luciq.kmp.modules.LuciqKmp
import ai.luciq.kmp.utils.InvocationEvents
import ai.luciq.kmp.utils.LogLevel

object LuciqDefaults {
    const val APP_TOKEN = "cbc8670bc383135c542429c2de400f6b"
    val invocationEvents = listOf(InvocationEvents.FloatingButton)
    val logLevel = LogLevel.Debug
    val appVariant: String? = null
}

fun initializeLuciq(configuration: LuciqConfiguration) {
    LuciqKmp.init(configuration)
}
