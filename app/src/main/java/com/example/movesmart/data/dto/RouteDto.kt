package com.example.movesmart.data.dto

data class RouteDto(
    val id: String,
    val durationMinutes: Int,
    val distanceKm: Double,
    val segments: List<JourneySegmentDto>,
    val co2SavingsGrams: Int
)
