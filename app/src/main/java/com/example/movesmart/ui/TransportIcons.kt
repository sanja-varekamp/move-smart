package com.example.movesmart.ui

import androidx.annotation.DrawableRes
import com.example.movesmart.R
import com.example.movesmart.data.model.TransportType

// Task 1 — deliberately kept in the ui package, not in data.model. The
// TransportType enum itself has no idea icons exist; how a mode is
// visually represented is a UI concern, not a domain concern. This keeps
// the domain model reusable regardless of how (or whether) a future UI
// chooses to represent transport modes visually.

@DrawableRes
fun TransportType.iconRes(): Int = when (this) {
    TransportType.WALK -> R.drawable.ic_walk
    TransportType.BUS -> R.drawable.ic_bus
    TransportType.BIKE -> R.drawable.ic_bike
    TransportType.TRAIN -> R.drawable.ic_train
    TransportType.CAR -> R.drawable.ic_car
}