package com.example.tp_log

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AccueilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_accueil)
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

        findViewById<Button>(R.id.btnTp04).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp05).setOnClickListener {
            val intent = Intent(this, Tp05Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp07).setOnClickListener {
            val intent = Intent(this, Tp07Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp08).setOnClickListener {
            val intent = Intent(this, Tp08Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp09).setOnClickListener {
            val intent = Intent(this, Tp09Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp10).setOnClickListener {
            val intent = Intent(this, Tp10Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp11).setOnClickListener {
            val intent = Intent(this, Tp11Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp12).setOnClickListener {
            val intent = Intent(this, Tp12Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp13).setOnClickListener {
            val intent = Intent(this, Tp13Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnTp14).setOnClickListener {
            val intent = Intent(this, Tp14Activity::class.java)
            startActivity(intent)
        }
    }
}
