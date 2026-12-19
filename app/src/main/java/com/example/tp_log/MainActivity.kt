package com.example.tp_log

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private fun nomComplet(prenom: String, nom: String) = "$prenom $nom"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val txtNom = findViewById<TextView>(R.id.txtNom)
        txtNom.text = nomComplet("Salma", "Alami")
        android.util.Log.d("TP04", "Carte affichée")
    }
}