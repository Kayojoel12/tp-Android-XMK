package com.example.tp_log

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp09Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tp09)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edit = findViewById<EditText>(R.id.editNom)
        findViewById<Button>(R.id.btnOuvrir).setOnClickListener {
            val nom = edit.text.toString().trim()
            if (nom.isEmpty()) {
                edit.error = "Nom obligatoire"
                return@setOnClickListener
            }
            val intention = Intent(this, ProfilActivity::class.java)
            intention.putExtra("nom", nom)
            intention.putExtra("filiere", findViewById<EditText>(R.id.editFiliere).text.toString().trim())
            startActivity(intention)
        }
    }

    override fun onStart() { super.onStart(); android.util.Log.d("TP09", "onStart") }
    override fun onResume() { super.onResume(); android.util.Log.d("TP09", "onResume") }
    override fun onPause() { super.onPause(); android.util.Log.d("TP09", "onPause") }
    override fun onStop() { super.onStop(); android.util.Log.d("TP09", "onStop") }
}
