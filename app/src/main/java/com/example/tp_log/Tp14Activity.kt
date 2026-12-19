package com.example.tp_log

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp14Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tp14)
        val root = findViewById<android.view.View>(R.id.root)
        val pl = root.paddingLeft
        val pt = root.paddingTop
        val pr = root.paddingRight
        val pb = root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(pl + systemBars.left, pt + systemBars.top, pr + systemBars.right, pb + systemBars.bottom)
            insets
        }

        val prefs = getSharedPreferences("profil", MODE_PRIVATE)
        val nom = findViewById<EditText>(R.id.editNom)
        val note = findViewById<EditText>(R.id.editNote)
        val statut = findViewById<TextView>(R.id.txtStatut)
        val note2 = findViewById<EditText>(R.id.editNote2)
        val date = findViewById<TextView>(R.id.txtDate)
        val derniere = prefs.getString("date", null)
        date.text = if (derniere == null) "" else "Modifié le $derniere"

        nom.setText(prefs.getString("nom", ""))
        try {
            if (fileList().contains("note.txt")) {
                note.setText(openFileInput("note.txt").bufferedReader().use { it.readText() })
            }
            if (fileList().contains("note2.txt")) {
                note2.setText(openFileInput("note2.txt").bufferedReader().use { it.readText() })
            }
        } catch (e: java.io.IOException) { statut.text = "Lecture impossible" }

        findViewById<Button>(R.id.btnEnregistrer).setOnClickListener {
            try {
                openFileOutput("note.txt", MODE_PRIVATE).bufferedWriter().use {
                    it.write(note.text.toString())
                }
                openFileOutput("note2.txt", MODE_PRIVATE).bufferedWriter().use {
                    it.write(note2.text.toString())
                }
                val maintenant = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.FRANCE).format(Date())
                prefs.edit().putString("nom", nom.text.toString()).putString("date", maintenant).apply()
                statut.text = "Enregistré"
                date.text = "Modifié le $maintenant"
            } catch (e: java.io.IOException) { statut.text = "Écriture impossible" }
        }

        findViewById<Button>(R.id.btnEffacer).setOnClickListener {
            if ((fileList().contains("note.txt") && !deleteFile("note.txt")) ||
                (fileList().contains("note2.txt") && !deleteFile("note2.txt"))) {
                statut.text = "Effacement impossible"
                return@setOnClickListener
            }
            prefs.edit().clear().apply()
            nom.text.clear(); note.text.clear(); note2.text.clear(); statut.text = "Effacé"
            date.text = ""
        }
    }
}
