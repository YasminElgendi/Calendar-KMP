package com.luciq.calendar.model

import java.util.UUID

data class Event(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val year: Int,
    val month: Int,   // 1-based (January = 1)
    val day: Int
)
