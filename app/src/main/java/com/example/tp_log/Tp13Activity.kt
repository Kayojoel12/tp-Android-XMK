package com.example.tp_log

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Tp13Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tp13)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val progress = findViewById<ProgressView>(R.id.progressView)
        progress.progression = savedInstanceState?.getInt("progression") ?: 0
        findViewById<Button>(R.id.btnAugmenter).setOnClickListener {
            progress.progression += 10
        }
        findViewById<Button>(R.id.btnReinitialiser).setOnClickListener {
            progress.progression = 0
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("progression", findViewById<ProgressView>(R.id.progressView).progression)
        super.onSaveInstanceState(outState)
    }
}
