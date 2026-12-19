package com.example.tp_log

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp10Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tp10)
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

        val groupes = listOf(Groupe("CI 1", 28), Groupe("CI 2", 26), Groupe("CI 3", 24))
        val liste = findViewById<ListView>(R.id.groupesView)
        val adapter = GroupeAdapter(this, groupes)
        liste.adapter = adapter

        liste.setOnItemClickListener { _, _, position, _ ->
            val courant = liste.adapter as GroupeAdapter
            Toast.makeText(this, "Groupe ${courant.getItem(position).code}", Toast.LENGTH_SHORT).show()
        }

        findViewById<EditText>(R.id.editRecherche).addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val texte = s.toString().trim()
                val filtre = groupes.filter { it.code.contains(texte, ignoreCase = true) }
                liste.adapter = GroupeAdapter(this@Tp10Activity, filtre)
            }
        })
    }
}
