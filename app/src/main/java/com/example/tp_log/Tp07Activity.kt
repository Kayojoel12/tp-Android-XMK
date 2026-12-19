package com.example.tp_log

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp07Activity : AppCompatActivity() {
    private var compteur = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tp07)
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

        val txt = findViewById<TextView>(R.id.txtCompteur)
        val plus = findViewById<Button>(R.id.btnPlus)
        compteur = savedInstanceState?.getInt("score") ?: 0
        txt.text = compteur.toString()

        plus.setOnClickListener {
            if (compteur < 100) compteur++
            txt.text = compteur.toString()
        }
        findViewById<Button>(R.id.btnPlus5).setOnClickListener {
            compteur = (compteur + 5).coerceAtMost(100)
            txt.text = compteur.toString()
        }
        findViewById<Button>(R.id.btnMoins).setOnClickListener {
            if (compteur > 0) compteur--
            txt.text = compteur.toString()
        }
        findViewById<Button>(R.id.btnReset).setOnClickListener {
            compteur = 0
            txt.text = compteur.toString()
            Toast.makeText(this, "Compteur réinitialisé", Toast.LENGTH_SHORT).show()
        }
        plus.setOnLongClickListener {
            compteur = (compteur + 10).coerceAtMost(100)
            txt.text = compteur.toString()
            true
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("score", compteur)
        super.onSaveInstanceState(outState)
    }
}
