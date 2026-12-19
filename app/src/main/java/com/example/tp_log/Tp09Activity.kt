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
