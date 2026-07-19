package com.example.movesmart.data.model

data class JourneySegment(
    val mode: TransportType,
    val description: String,
    val durationMinutes: Int
)
