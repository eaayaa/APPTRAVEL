package com.eayaa.flightapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.eayaa.flightapp.R
import com.eayaa.flightapp.adapter.FlightViewHolder
import com.eayaa.flightapp.model.Flight

class FlightAdapter(
    private var flights: List<Flight>,
    private val onItemClick: (Flight) -> Unit
) : RecyclerView.Adapter<FlightViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlightViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_flight, parent, false)
        return FlightViewHolder(view)
    }

    override fun onBindViewHolder(holder: FlightViewHolder, position: Int) {
        val flight = flights[position]

        holder.apply {
            // Info airline
            airlineName.text = flight.airline
            airlineLogo.setImageResource(flight.airlineLogo)

            // Détails du vol
            departureCity.text = flight.departureCity
            arrivalCity.text = flight.arrivalCity
            departureTime.text = flight.departureTime
            arrivalTime.text = flight.arrivalTime
            duration.text = flight.duration
            price.text = flight.price

            // Badge repas
            mealBadge.visibility = if (flight.hasMeal) View.VISIBLE else View.GONE

            // Code promo
            promoCode.text = flight.promoDescription

            // Badge promotion
            if (flight.isPromoted) {
                promotedBadge.visibility = View.VISIBLE
                promotedBadge.text = flight.promoCode
                cardView.strokeWidth = 6
                cardView.strokeColor = ContextCompat.getColor(
                    itemView.context,
                    R.color.blue_primary
                )
            } else {
                promotedBadge.visibility = View.GONE
                cardView.strokeWidth = 0
            }

            // Click
            itemView.setOnClickListener {
                onItemClick(flight)
            }
        }
    }

    override fun getItemCount() = flights.size

    fun updateFlights(newFlights: List<Flight>) {
        flights = newFlights
        notifyDataSetChanged()
    }
}
