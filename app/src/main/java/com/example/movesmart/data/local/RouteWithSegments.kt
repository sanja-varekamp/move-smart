package com.example.movesmart.data.local

import androidx.room.Embedded
import androidx.room.Relation

// Task 4 — Room's relation mechanism: reading a route back out joins its
// segments automatically, based on CachedRouteEntity.id matching
// CachedSegmentEntity.routeId
data class RouteWithSegments(
    @Embedded val route: CachedRouteEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "routeId"
    )
    val segments: List<CachedSegmentEntity>
)