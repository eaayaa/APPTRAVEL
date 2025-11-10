package com.eayaa.flightapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.eayaa.flightapp.adapter.FlightAdapter
import com.eayaa.flightapp.model.Flight

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var flightAdapter: FlightAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Assurez-vous que R.layout.activity_main est bien votre fichier XML principal
        setContentView(R.layout.activity_main)

        setupRecyclerView()
        loadFlights()
        // Note: Ici, vous ajouteriez la logique pour l'en-tête (gestion des clics Retour/Éditer)
    }

    private fun setupRecyclerView() {
        // L'ID 'recyclerView' vient de votre fichier activity_main.xml corrigé.
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        flightAdapter = FlightAdapter(emptyList()) { flight ->
            onFlightClicked(flight)
        }

        recyclerView.adapter = flightAdapter
        recyclerView.itemAnimator = DefaultItemAnimator()
    }

    private fun loadFlights() {
        // Liste des vols basée sur le design de l'image fournie
        val flights = listOf(
            Flight(
                airline = "Indigo",
                airlineLogo = R.drawable.ic_indigo, // Assurez-vous d'avoir ce drawable
                departureCity = "DEL",
                arrivalCity = "BLR",
                departureTime = "06:30",
                arrivalTime = "10:45",
                duration = "04h 15m",
                price = "7,319",
                hasMeal = true,
                promoCode = "",
                promoDescription = "Use Code : Flyaway60 and get 60% instant cashback",
                isPromoted = false // Mis à 'false' pour correspondre au design (pas de bordure bleue)
            ),
            Flight(
                airline = "Vistara",
                airlineLogo = R.drawable.ic_vistara, // Assurez-vous d'avoir ce drawable
                departureCity = "DEL",
                arrivalCity = "BLR",
                departureTime = "07:15",
                arrivalTime = "09:40",
                duration = "02h 25m",
                price = "7,319",
                hasMeal = true,
                promoCode = "",
                promoDescription = "Use Code : Flyaway60 and get 60% instant cashback",
                isPromoted = false
            ),
            Flight(
                airline = "Spicejet",
                airlineLogo = R.drawable.ic_spicejet, // Assurez-vous d'avoir ce drawable
                departureCity = "DEL",
                arrivalCity = "BLR",
                departureTime = "07:55",
                arrivalTime = "10:05",
                duration = "02h 10m",
                price = "7,319",
                hasMeal = true,
                promoCode = "",
                promoDescription = "User GIUNIQUE and get Rs.250 instant discount", // Correction basée sur le design
                isPromoted = false
            ),
            Flight(
                airline = "Indigo",
                airlineLogo = R.drawable.ic_indigo,
                departureCity = "DEL",
                arrivalCity = "BLR",
                departureTime = "08:45",
                arrivalTime = "11:10",
                duration = "02h 25m",
                price = "7,319",
                hasMeal = true,
                promoCode = "",
                promoDescription = "Use Code : Flyaway60 and get 60% instant cashback",
                isPromoted = false
            ),
            // AJOUT DU VOL EMIRATES (manquant dans votre fichier précédent)
            Flight(
                airline = "Emirates",
                airlineLogo = R.drawable.ic_emirates, // Assurez-vous d'avoir ce drawable
                departureCity = "DEL",
                arrivalCity = "BLR",
                departureTime = "10:00",
                arrivalTime = "12:15",
                duration = "02h 15m",
                price = "7,319",
                hasMeal = true,
                promoCode = "",
                promoDescription = "User GIUNIQUE and get Rs.250 instant discount",
                isPromoted = false
            ),
            // Ajout des vols Indigo répétitifs de la fin
            Flight(
                airline = "Indigo",
                airlineLogo = R.drawable.ic_indigo,
                departureCity = "DEL",
                arrivalCity = "BLR",
                departureTime = "06:30",
                arrivalTime = "10:45",
                duration = "04h 15m",
                price = "7,319",
                hasMeal = true,
                promoCode = "",
                promoDescription = "Use Code : Flyaway60 and get 60% instant cashback",
                isPromoted = false
            ),
            Flight(
                airline = "Indigo",
                airlineLogo = R.drawable.ic_vistara,
                departureCity = "DEL",
                arrivalCity = "BLR",
                departureTime = "06:30",
                arrivalTime = "10:45",
                duration = "04h 15m",
                price = "7,319",
                hasMeal = true,
                promoCode = "",
                promoDescription = "User GIUNIQUE and get Rs.250 instant discount",
                isPromoted = false
            )
        )

        flightAdapter.updateFlights(flights)
    }

    private fun onFlightClicked(flight: Flight) {
        Toast.makeText(
            this,
            "Vol sélectionné: ${flight.airline} à ${flight.departureTime}",
            Toast.LENGTH_SHORT
        ).show()
        // Logique de navigation vers l'écran de détails
    }
}