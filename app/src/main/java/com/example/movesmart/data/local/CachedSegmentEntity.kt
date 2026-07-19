package com.example.movesmart.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Task 4 — a route's segments are stored as their own rows instead of flattening the data. routeId links
// each segment back to its parent CachedRouteEntity
@Entity(tableName = "cached_segments")
data class CachedSegmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val routeId: String,
    val mode: String,
    val description: String,
    val durationMinutes: Int,
    val orderIndex: Int
)