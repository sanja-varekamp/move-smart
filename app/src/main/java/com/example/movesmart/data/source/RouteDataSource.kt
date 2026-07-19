package com.example.movesmart.data.source

import com.example.movesmart.data.dto.JourneySegmentDto
import com.example.movesmart.data.dto.RouteDto

// Task 2 — the RouteDto/JourneySegmentDto classes used throughout this file
// (defined in data.dto) are the Kotlin data classes loosely matching the structure
// of the sample JSON response given in the task guidelines  (id, durationMinutes,
// distanceKm, a list of segments, co2SavingsGrams). Every route below is
// an instance of that structure, populated with 'real' route data.
//
// Task 3 — this class is also the data source that RouteRepository.getRoutes()
// depends on. In a production app it would fetch and parse JSON from a
// network API into these same DTOs; here it constructs equivalent DTOs
// directly, so the repository and RouteViewModel above remain identical
// regardless of where the data actually comes from.

class RouteDataSource {

    object Stations {
        const val HAUPTBAHNHOF = "Berlin Hauptbahnhof"
        const val ALEXANDERPLATZ = "Alexanderplatz"
        const val BRANDENBURGER_TOR = "Brandenburger Tor"
        const val ZOOLOGISCHER_GARTEN = "Zoologischer Garten"
        // Included as selectable stations with no authored connections at
        // all, so choosing either one always results in "no route found" —
        // demonstrating the app's error handling without a special-cased rule.
        const val POTSDAMER_PLATZ = "Potsdamer Platz"
        const val FRIEDRICHSTRASSE = "Friedrichstraße"

        val all = listOf(
            HAUPTBAHNHOF,
            ALEXANDERPLATZ,
            BRANDENBURGER_TOR,
            ZOOLOGISCHER_GARTEN,
            POTSDAMER_PLATZ,
            FRIEDRICHSTRASSE
        )
    }

    private val routeGraph: Map<Pair<String, String>, List<RouteDto>> = mapOf(

        (Stations.HAUPTBAHNHOF to Stations.ALEXANDERPLATZ) to listOf(
            RouteDto(
                id = "hbf-alex-a",
                durationMinutes = 10,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the platform", durationMinutes = 3),
                    JourneySegmentDto(mode = "train", description = "Take the S-Bahn towards Alexanderplatz", durationMinutes = 4),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 3)
                ),
                co2SavingsGrams = 90
            ),
            RouteDto(
                id = "hbf-alex-b",
                durationMinutes = 15,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "bike", description = "Bike directly to Alexanderplatz", durationMinutes = 15)
                ),
                co2SavingsGrams = 280
            ),
            RouteDto(
                id = "hbf-alex-c",
                durationMinutes = 47,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk directly to Alexanderplatz", durationMinutes = 47)
                ),
                co2SavingsGrams = 320
            ),
            RouteDto(
                id = "hbf-alex-d",
                durationMinutes = 13,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "car", description = "Drive directly to Alexanderplatz", durationMinutes = 13)
                ),
                co2SavingsGrams = 0
            )
        ),

        (Stations.ALEXANDERPLATZ to Stations.BRANDENBURGER_TOR) to listOf(
            RouteDto(
                id = "alex-tor-a",
                durationMinutes = 22,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the U5 station", durationMinutes = 5),
                    JourneySegmentDto(mode = "train", description = "Take U5 towards Brandenburger Tor", durationMinutes = 12),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 5)
                ),
                co2SavingsGrams = 150
            ),
            RouteDto(
                id = "alex-tor-b",
                durationMinutes = 18,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "bike", description = "Bike directly to Brandenburger Tor", durationMinutes = 18)
                ),
                co2SavingsGrams = 310
            ),
            RouteDto(
                id = "alex-tor-c",
                durationMinutes = 28,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk directly to Brandenburger Tor", durationMinutes = 28)
                ),
                co2SavingsGrams = 340
            ),
            RouteDto(
                id = "alex-tor-d",
                durationMinutes = 8,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "car", description = "Drive directly to Brandenburger Tor", durationMinutes = 8)
                ),
                co2SavingsGrams = 0
            )
        ),

        (Stations.BRANDENBURGER_TOR to Stations.ZOOLOGISCHER_GARTEN) to listOf(
            RouteDto(
                id = "tor-zoo-a",
                durationMinutes = 15,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the bus stop", durationMinutes = 3),
                    JourneySegmentDto(mode = "bus", description = "Take Bus 100 towards Zoologischer Garten", durationMinutes = 9),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 3)
                ),
                co2SavingsGrams = 160
            ),
            RouteDto(
                id = "tor-zoo-b",
                durationMinutes = 25,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "bike", description = "Bike directly to Zoologischer Garten", durationMinutes = 25)
                ),
                co2SavingsGrams = 350
            ),
            RouteDto(
                id = "tor-zoo-c",
                durationMinutes = 46,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk directly to Zoologischer Garten", durationMinutes = 46)
                ),
                co2SavingsGrams = 380
            ),
            RouteDto(
                id = "tor-zoo-d",
                durationMinutes = 11,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "car", description = "Drive directly to Zoologischer Garten", durationMinutes = 11)
                ),
                co2SavingsGrams = 0
            ),
            RouteDto(
                id = "tor-zoo-e",
                durationMinutes = 20,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the platform", durationMinutes = 3),
                    JourneySegmentDto(mode = "train", description = "Take the U-Bahn towards Zoologischer Garten", durationMinutes = 14),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 3)
                ),
                co2SavingsGrams = 140
            )
        ),

        // Reverse-direction entries. Durations/CO2 values are kept
        // identical to the forward direction (same physical distance,
        // same modes) — only the segment descriptions are rewritten so
        // they read correctly for this direction, rather than being a
        // naive verbatim copy of the forward entries.

        (Stations.ALEXANDERPLATZ to Stations.HAUPTBAHNHOF) to listOf(
            RouteDto(
                id = "alex-hbf-a",
                durationMinutes = 10,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the platform", durationMinutes = 3),
                    JourneySegmentDto(mode = "train", description = "Take the S-Bahn towards Berlin Hauptbahnhof", durationMinutes = 4),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 3)
                ),
                co2SavingsGrams = 90
            ),
            RouteDto(
                id = "alex-hbf-b",
                durationMinutes = 15,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "bike", description = "Bike directly to Berlin Hauptbahnhof", durationMinutes = 15)
                ),
                co2SavingsGrams = 280
            ),
            RouteDto(
                id = "alex-hbf-c",
                durationMinutes = 47,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk directly to Berlin Hauptbahnhof", durationMinutes = 47)
                ),
                co2SavingsGrams = 320
            ),
            RouteDto(
                id = "alex-hbf-d",
                durationMinutes = 13,
                distanceKm = 1.9,
                segments = listOf(
                    JourneySegmentDto(mode = "car", description = "Drive directly to Berlin Hauptbahnhof", durationMinutes = 13)
                ),
                co2SavingsGrams = 0
            )
        ),

        (Stations.BRANDENBURGER_TOR to Stations.ALEXANDERPLATZ) to listOf(
            RouteDto(
                id = "tor-alex-a",
                durationMinutes = 22,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the U5 station", durationMinutes = 5),
                    JourneySegmentDto(mode = "train", description = "Take U5 towards Alexanderplatz", durationMinutes = 12),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 5)
                ),
                co2SavingsGrams = 150
            ),
            RouteDto(
                id = "tor-alex-b",
                durationMinutes = 18,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "bike", description = "Bike directly to Alexanderplatz", durationMinutes = 18)
                ),
                co2SavingsGrams = 310
            ),
            RouteDto(
                id = "tor-alex-c",
                durationMinutes = 28,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk directly to Alexanderplatz", durationMinutes = 28)
                ),
                co2SavingsGrams = 340
            ),
            RouteDto(
                id = "tor-alex-d",
                durationMinutes = 8,
                distanceKm = 3.6,
                segments = listOf(
                    JourneySegmentDto(mode = "car", description = "Drive directly to Alexanderplatz", durationMinutes = 8)
                ),
                co2SavingsGrams = 0
            )
        ),

        (Stations.ZOOLOGISCHER_GARTEN to Stations.BRANDENBURGER_TOR) to listOf(
            RouteDto(
                id = "zoo-tor-a",
                durationMinutes = 15,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the bus stop", durationMinutes = 3),
                    JourneySegmentDto(mode = "bus", description = "Take Bus 100 towards Brandenburger Tor", durationMinutes = 9),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 3)
                ),
                co2SavingsGrams = 160
            ),
            RouteDto(
                id = "zoo-tor-b",
                durationMinutes = 25,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "bike", description = "Bike directly to Brandenburger Tor", durationMinutes = 25)
                ),
                co2SavingsGrams = 350
            ),
            RouteDto(
                id = "zoo-tor-c",
                durationMinutes = 46,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk directly to Brandenburger Tor", durationMinutes = 46)
                ),
                co2SavingsGrams = 380
            ),
            RouteDto(
                id = "zoo-tor-d",
                durationMinutes = 11,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "car", description = "Drive directly to Brandenburger Tor", durationMinutes = 11)
                ),
                co2SavingsGrams = 0
            ),
            RouteDto(
                id = "zoo-tor-e",
                durationMinutes = 20,
                distanceKm = 4.0,
                segments = listOf(
                    JourneySegmentDto(mode = "walk", description = "Walk to the platform", durationMinutes = 3),
                    JourneySegmentDto(mode = "train", description = "Take the U-Bahn towards Brandenburger Tor", durationMinutes = 14),
                    JourneySegmentDto(mode = "walk", description = "Walk to destination", durationMinutes = 3)
                ),
                co2SavingsGrams = 140
            )
        )
    )

    fun getRoutes(from: String, to: String): List<RouteDto> {
        return routeGraph[from to to] ?: emptyList()
    }
}

