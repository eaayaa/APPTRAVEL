package com.eayaa.flightapp.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.eayaa.flightapp.R
import com.google.android.material.card.MaterialCardView

class FlightViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val airlineLogo: ImageView = itemView.findViewById(R.id.airlineLogo)
    val airlineName: TextView = itemView.findViewById(R.id.airlineName)
    val departureCity: TextView = itemView.findViewById(R.id.departureCity)
    val arrivalCity: TextView = itemView.findViewById(R.id.arrivalCity)
    val departureTime: TextView = itemView.findViewById(R.id.departureTime)
    val arrivalTime: TextView = itemView.findViewById(R.id.arrivalTime)
    val duration: TextView = itemView.findViewById(R.id.duration)
    val price: TextView = itemView.findViewById(R.id.price)
    val mealBadge: TextView = itemView.findViewById(R.id.mealBadge)
    val promoCode: TextView = itemView.findViewById(R.id.promoCode)
    val promotedBadge: TextView = itemView.findViewById(R.id.promotedBadge)
    val cardView: MaterialCardView = itemView.findViewById(R.id.cardView)
}