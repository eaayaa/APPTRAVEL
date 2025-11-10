package com.eayaa.flightapp

data class BoardingPass(
    val date: String,
    val departureCode: String,
    val arrivalCode: String,
    val duration: String,
    val passengerCount: String,
    val mealType: String,
    val passengerName: String,
    val flightType: String,
    val flightCode: String,
    val boardingTime: String,
    val gate: String,
    val terminal: String,
    val seatNumber: String
    // Le code-barres n'est généralement pas stocké comme une simple chaîne
)