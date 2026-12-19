package com.example.tp_log

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp08Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tp08)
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

        val filieres = listOf("CI 1", "CI 2", "CI 3")
        val spinner = findViewById<Spinner>(R.id.spinnerFiliere)
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, filieres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        val nom = findViewById<EditText>(R.id.editNom)
        val email = findViewById<EditText>(R.id.editEmail)
        val telephone = findViewById<EditText>(R.id.editTelephone)
        val modalite = findViewById<RadioGroup>(R.id.radioModalite)
        val conditions = findViewById<CheckBox>(R.id.checkConditions)
        findViewById<Button>(R.id.btnValider).setOnClickListener {
            erreur(nom, null); erreur(email, null); erreur(telephone, null)
            val n = nom.text.toString().trim()
            val e = email.text.toString().trim()
            if (n.isBlank()) {
                erreur(nom, "Nom obligatoire")
                return@setOnClickListener
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()) {
                erreur(email, "Adresse e-mail invalide")
                return@setOnClickListener
            }
            val t = telephone.text.toString().replace(" ", "")
            if (!Regex("^0[5-7][0-9]{8}$").matches(t)) {
                erreur(telephone, "Téléphone invalide (ex. 0612345678)")
                return@setOnClickListener
            }
            if (modalite.checkedRadioButtonId == -1 || !conditions.isChecked) {
                Toast.makeText(this, "Choisir une modalité et accepter les conditions", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val choix = findViewById<RadioButton>(modalite.checkedRadioButtonId).text
            AlertDialog.Builder(this).setTitle("Inscription validée")
                .setMessage("$n\n$e\n$t\n${spinner.selectedItem} — $choix")
                .setPositiveButton("OK", null).show()
        }
    }

    // Affiche le message sous le champ encadré, comme sur la maquette
    private fun erreur(champ: EditText, message: String?) {
        val cadre = champ.parent?.parent as? com.google.android.material.textfield.TextInputLayout
        if (cadre != null) cadre.error = message else champ.error = message
    }
}
