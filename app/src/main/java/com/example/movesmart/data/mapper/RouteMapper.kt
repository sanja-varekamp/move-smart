package com.example.movesmart.data.mapper

import com.example.movesmart.data.dto.JourneySegmentDto
import com.example.movesmart.data.dto.RouteDto
import com.example.movesmart.data.model.Route
import com.example.movesmart.data.model.JourneySegment
import com.example.movesmart.data.model.TransportType

// Task 2 — maps network-shaped DTOs into internal domain models,
// keeping external data format separate from internal application logic.

fun JourneySegmentDto.toDomain(): JourneySegment = JourneySegment(
    mode = TransportType.valueOf(mode.uppercase()),
    description = description,
    durationMinutes = durationMinutes
)

fun RouteDto.toDomain(): Route = Route(
    id = id,
    durationMinutes = durationMinutes,
    distanceKm = distanceKm,
    segments = segments.map { it.toDomain() },
    co2SavingsGrams = co2SavingsGrams
)