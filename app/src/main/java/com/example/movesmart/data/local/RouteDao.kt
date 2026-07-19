package com.example.movesmart.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface RouteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoute(route: CachedRouteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSegments(segments: List<CachedSegmentEntity>)

    @Transaction
    @Query("SELECT * FROM cached_routes WHERE fromStation = :from AND toStation = :to")
    suspend fun getCachedRoutes(from: String, to: String): List<RouteWithSegments>
}