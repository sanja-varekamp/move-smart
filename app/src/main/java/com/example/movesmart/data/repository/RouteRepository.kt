package com.example.movesmart.data.repository

import com.example.movesmart.data.local.CachedRouteEntity
import com.example.movesmart.data.local.CachedSegmentEntity
import com.example.movesmart.data.local.RouteDao
import com.example.movesmart.data.local.RouteWithSegments
import com.example.movesmart.data.mapper.toDomain
import com.example.movesmart.data.model.JourneySegment
import com.example.movesmart.data.model.Route
import com.example.movesmart.data.model.TransportType
import com.example.movesmart.data.source.RouteDataSource
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// Thrown when a from/to pair has no entry in the route graph; e.g. an
// intentionally unconnected pair like Hauptbahnhof <-> Zoologischer Garten,
// or either of the two stations with no authored connections at all.
// The ViewModel catches this and surfaces it as a genuine error state,
// not just an empty success
class NoRouteFoundException(from: String, to: String) :
    Exception("No route available between $from and $to")

open class RouteRepository(
    private val dataSource: RouteDataSource = RouteDataSource(),
    private val routeDao: RouteDao? = null
) {

    var simulateDataSourceUnavailable: Boolean = false

    // Task 3 — suspend function
    open suspend fun getRoutes(from: String, to: String): List<Route> {
        return withContext(Dispatchers.IO) {
            // Artificial delay so the loading state is genuinely visible
            delay(1200)

            if (simulateDataSourceUnavailable) {
                return@withContext readFromCache(from, to)
                    ?: throw NoRouteFoundException(from, to)
            }

            val dtos = dataSource.getRoutes(from, to)
            if (dtos.isEmpty()) {
                return@withContext readFromCache(from, to)
                    ?: throw NoRouteFoundException(from, to)
            }

            val routes = dtos.map { it.toDomain() }
            writeToCache(from, to, routes)
            routes
        }
    }

    private suspend fun writeToCache(from: String, to: String, routes: List<Route>) {
        val dao = routeDao ?: return
        routes.forEach { route ->
            val routeEntity = CachedRouteEntity(
                id = route.id,
                fromStation = from,
                toStation = to,
                durationMinutes = route.durationMinutes,
                distanceKm = route.distanceKm,
                co2SavingsGrams = route.co2SavingsGrams
            )
            val segmentEntities = route.segments.mapIndexed { index, segment ->
                CachedSegmentEntity(
                    routeId = route.id,
                    mode = segment.mode.name.lowercase(),
                    description = segment.description,
                    durationMinutes = segment.durationMinutes,
                    orderIndex = index
                )
            }
            dao.insertRoute(routeEntity)
            dao.insertSegments(segmentEntities)
        }
    }

    private suspend fun readFromCache(from: String, to: String): List<Route>? {
        val dao = routeDao ?: return null
        val cached: List<RouteWithSegments> = dao.getCachedRoutes(from, to)
        if (cached.isEmpty()) return null

        return cached.map { entry ->
            Route(
                id = entry.route.id,
                durationMinutes = entry.route.durationMinutes,
                distanceKm = entry.route.distanceKm,
                segments = entry.segments
                    .sortedBy { it.orderIndex }
                    .map { seg ->
                        JourneySegment(
                            mode = TransportType.valueOf(seg.mode.uppercase()),
                            description = seg.description,
                            durationMinutes = seg.durationMinutes
                        )
                    },
                co2SavingsGrams = entry.route.co2SavingsGrams
            )
        }
    }
}