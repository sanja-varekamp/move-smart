package com.example.movesmart.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.movesmart.R
import com.example.movesmart.data.model.Route
import com.example.movesmart.data.model.primaryMode
import com.google.android.material.card.MaterialCardView

// Task 1 — this class belongs to the UI layer: it only displays Route
// domain objects

class RouteAdapter(
    private var routes: List<Route> = emptyList()
) : RecyclerView.Adapter<RouteAdapter.RouteViewHolder>() {

    // Tracks which card positions are currently expanded, since
    // RecyclerView recycles views while scrolling — without this, a
    // recycled card could incorrectly inherit another card's expanded
    // state.
    private val expandedPositions = mutableSetOf<Int>()

    // The highest CO2 savings value in the current result set. Any route
    // matching this value (ties included) is visually highlighted as the
    // most eco-friendly option among the routes actually returned.
    private var maxCo2Savings: Int = 0

    fun submitList(newRoutes: List<Route>) {
        routes = newRoutes
        expandedPositions.clear()
        maxCo2Savings = newRoutes.maxOfOrNull { it.co2SavingsGrams } ?: 0
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RouteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_route, parent, false)
        return RouteViewHolder(view)
    }

    override fun onBindViewHolder(holder: RouteViewHolder, position: Int) {
        val isExpanded = expandedPositions.contains(position)
        val route = routes[position]
        val isBestForCo2 = route.co2SavingsGrams == maxCo2Savings
        holder.bind(route, isExpanded, isBestForCo2) {
            if (isExpanded) expandedPositions.remove(position) else expandedPositions.add(position)
            notifyItemChanged(position)
        }
    }
    override fun getItemCount(): Int = routes.size

    class RouteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cardView: MaterialCardView = itemView as MaterialCardView
        private val primaryModeIcon: android.widget.ImageView = itemView.findViewById(R.id.primaryModeIcon)
        private val durationText: TextView = itemView.findViewById(R.id.durationText)
        private val distanceText: TextView = itemView.findViewById(R.id.distanceText)
        private val co2Text: com.google.android.material.chip.Chip = itemView.findViewById(R.id.co2Text)
        private val detailsToggle: TextView = itemView.findViewById(R.id.detailsToggle)
        private val segmentsContainer: android.widget.LinearLayout = itemView.findViewById(R.id.segmentsContainer)

        fun bind(route: Route, isExpanded: Boolean, isBestForCo2: Boolean, onToggleClicked: () -> Unit) {
            primaryModeIcon.setImageResource(route.primaryMode.iconRes())
            durationText.text = "${route.durationMinutes} min"
            distanceText.text = "${route.distanceKm} km"
            co2Text.text = "${route.co2SavingsGrams}g CO\u2082 saved"

            val context = itemView.context
            if (isBestForCo2) {
                cardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.highlight_green_light))
                cardView.strokeColor = ContextCompat.getColor(context, R.color.dark_green)
                cardView.strokeWidth = (2 * context.resources.displayMetrics.density).toInt()
            } else {
                cardView.setCardBackgroundColor(ContextCompat.getColor(context, R.color.card_gray))
                cardView.strokeWidth = 0
            }

            segmentsContainer.visibility = if (isExpanded) View.VISIBLE else View.GONE
            detailsToggle.text = if (isExpanded) "Hide trip details" else "See trip details"
            detailsToggle.setOnClickListener { onToggleClicked() }


            segmentsContainer.removeAllViews()
            val density = itemView.context.resources.displayMetrics.density
            route.segments.forEachIndexed { index, segment ->
                if (index > 0) {
                    val divider = View(itemView.context).apply {
                        layoutParams = android.widget.LinearLayout.LayoutParams(
                            android.widget.LinearLayout.LayoutParams.MATCH_PARENT,  (1 * density).toInt()
                        ).apply {
                            topMargin = (8 * density).toInt()
                            bottomMargin = (8 * density).toInt()
                        }
                        setBackgroundColor(0x1F000000)
                    }
                    segmentsContainer.addView(divider)
                }

                val segmentView = LayoutInflater.from(itemView.context)
                    .inflate(R.layout.item_segment, segmentsContainer, false)

                val icon = segmentView.findViewById<android.widget.ImageView>(R.id.segmentIcon)
                val label = segmentView.findViewById<TextView>(R.id.segmentLabel)
                val description = segmentView.findViewById<TextView>(R.id.segmentDescription)

                icon.setImageResource(segment.mode.iconRes())
                label.text = "${segment.mode.name.lowercase().replaceFirstChar { it.uppercase() }} (${segment.durationMinutes}m)"
                description.text = segment.description

                segmentsContainer.addView(segmentView)
            }
        }
    }
}