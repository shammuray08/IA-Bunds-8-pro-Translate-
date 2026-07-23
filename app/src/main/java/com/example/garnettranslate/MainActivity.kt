package com.example.garnettranslate

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var modeTitle: TextView
    private lateinit var modeDescription: TextView
    private lateinit var micSummary: TextView
    private lateinit var scoreView: TextView
    private lateinit var ancButton: MaterialButton
    private lateinit var transparencyButton: MaterialButton
    private lateinit var voiceButton: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        modeTitle = findViewById(R.id.modeTitle)
        modeDescription = findViewById(R.id.modeDescription)
        micSummary = findViewById(R.id.micSummary)
        scoreView = findViewById(R.id.scoreView)
        ancButton = findViewById(R.id.ancButton)
        transparencyButton = findViewById(R.id.transparencyButton)
        voiceButton = findViewById(R.id.voiceButton)

        ancButton.setOnClickListener { setMode("ANC") }
        transparencyButton.setOnClickListener { setMode("Transparency") }
        voiceButton.setOnClickListener { setMode("Voice Focus") }

        setMode("ANC")
    }

    private fun setMode(mode: String) {
        when (mode) {
            "Transparency" -> {
                modeTitle.text = "Modo transparencia"
                modeDescription.text = "La IA deja pasar el sonido del exterior para que puedas escuchar tu entorno sin quitarte los auriculares."
                micSummary.text = "Mic 1: entorno • Mic 2: referencia • Mic 3: voz"
                scoreView.text = "Clarity score: 86%"
            }
            "Voice Focus" -> {
                modeTitle.text = "Modo voz clara"
                modeDescription.text = "El algoritmo prioriza tu voz y reduce mejor el ruido de fondo en llamadas y grabaciones."
                micSummary.text = "Mic 1: voz principal • Mic 2: ruido • Mic 3: beamforming"
                scoreView.text = "Clarity score: 92%"
            }
            else -> {
                modeTitle.text = "Modo ANC"
                modeDescription.text = "La IA usa los tres micrófonos para analizar el ruido exterior y crear una cancelación activa más precisa."
                micSummary.text = "Mic 1: voz • Mic 2: ruido ambiental • Mic 3: cancelación"
                scoreView.text = "Clarity score: 89%"
            }
        }

        ancButton.isSelected = mode == "ANC"
        transparencyButton.isSelected = mode == "Transparency"
        voiceButton.isSelected = mode == "Voice Focus"
    }
}
