package com.example.movesmart.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Task 4 — local persistence for a single route. Keyed by the route's own
// id (already unique per RouteDataSource), plus the from/to pair it
// belongs to, so cached results can be looked up by station pair the
// same way RouteDataSource.getRoutes(from, to) works.
@Entity(tableName = "cached_routes")
data class CachedRouteEntity(
    @PrimaryKey val id: String,
    val fromStation: String,
    val toStation: String,
    val durationMinutes: Int,
    val distanceKm: Double,
    val co2SavingsGrams: Int
)