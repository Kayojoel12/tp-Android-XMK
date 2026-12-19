package com.example.tp_log

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profil)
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

        val nom = intent.getStringExtra("nom") ?: "Étudiant"
        val txt = findViewById<TextView>(R.id.txtBienvenue)
        txt.text = "Bienvenue, $nom"

        val filiere = intent.getStringExtra("filiere") ?: ""
        findViewById<TextView>(R.id.txtFiliere).text = "Filière : ${filiere.ifEmpty { "non renseignée" }}"

        findViewById<Button>(R.id.btnPartager).setOnClickListener {
            val partage = Intent(Intent.ACTION_SEND)
            partage.type = "text/plain"
            partage.putExtra(Intent.EXTRA_TEXT, "Profil étudiant : $nom — $filiere")
            startActivity(Intent.createChooser(partage, "Partager le profil"))
        }

        findViewById<Button>(R.id.btnRetour).setOnClickListener {
            finish()
        }
    }
}
