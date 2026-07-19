package com.example.movesmart.data.model

data class Route(
    val id: String,
    val durationMinutes: Int,
    val distanceKm: Double,
    val segments: List<JourneySegment>,
    val co2SavingsGrams: Int
)

val Route.primaryMode: TransportType
    get() = segments.firstOrNull { it.mode != TransportType.WALK }?.mode
        ?: TransportType.WALK