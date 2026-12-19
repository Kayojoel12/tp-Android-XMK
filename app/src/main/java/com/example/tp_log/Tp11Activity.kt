package com.example.tp_log

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Tp11Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tp11)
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

        val produits = listOf(
            Produit(1, "Clavier", 150.0),
            Produit(2, "Souris", 80.0),
            Produit(3, "Écran", 1200.0),
            Produit(4, "Casque", 200.0)
        )
        val recycler = findViewById<RecyclerView>(R.id.produitsView)
        recycler.layoutManager = GridLayoutManager(this, 2)
        val adapter = ProduitAdapter { produit ->
            Toast.makeText(this, "${produit.nom} : ${produit.prix} DH", Toast.LENGTH_SHORT).show()
        }
        recycler.adapter = adapter
        adapter.submitList(produits)

        findViewById<EditText>(R.id.editRecherche).addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val texte = s.toString().trim()
                adapter.submitList(produits.filter { it.nom.contains(texte, ignoreCase = true) })
            }
        })
    }
}
