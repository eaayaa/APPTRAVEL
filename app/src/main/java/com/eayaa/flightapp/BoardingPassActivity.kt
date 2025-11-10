package com.eayaa.flightapp

package com.eayaa.flightapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.eayaa.flightapp.model.BoardingPass

class BoardingPassActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_boarding_pass)

        val boardingPassData = createSampleBoardingPass()
        bindData(boardingPassData)

        findViewById<TextView>(R.id.backButton).setOnClickListener {
            onBackPressed()
        }
        // Logique de clic pour le bouton de téléchargement ici
    }

    private fun createSampleBoardingPass(): BoardingPass {
        return BoardingPass(
            date = "20 December 2022",
            departureCode = "DEL",
            arrivalCode = "BLR",
            duration = "04h 30m",
            passengerCount = "01 Adult",
            mealType = "Meal",
            passengerName = "Shreya Kumar",
            flightType = "Economy",
            flightCode = "IG-2105",
            boardingTime = "06:15 AM",
            gate = "A5",
            terminal = "T2",
            seatNumber = "A5"
        )
    }

    private fun bindData(data: BoardingPass) {
        // Liaison des données de la première section (incluse)
        findViewById<TextView>(R.id.flight_summary).findViewById<TextView>(R.id.tv_date).text = data.date
        // ... (autres champs de l'en-tête, omis pour la concision)

        // Liaison des données de la grille 1
        findViewById<TextView>(R.id.passengerName).text = data.passengerName
        findViewById<TextView>(R.id.flightType).text = data.flightType
        findViewById<TextView>(R.id.flightCode).text = data.flightCode

        // Liaison des données de la grille 2
        findViewById<TextView>(R.id.boardingTime).text = data.boardingTime
        findViewById<TextView>(R.id.gate).text = data.gate
        findViewById<TextView>(R.id.terminal).text = data.terminal
        findViewById<TextView>(R.id.seatNumber).text = data.seatNumber
    }
}