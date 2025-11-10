package com.eayaa.flightapp.model

data class Flight(
    val airline: String,
    val airlineLogo: Int,
    val departureCity: String,
    val arrivalCity: String,
    val departureTime: String,
    val arrivalTime: String,
    val duration: String,
    val price: String,
    val hasMeal: Boolean,
    val promoCode: String,
    val promoDescription: String,
    val isPromoted: Boolean = false
)