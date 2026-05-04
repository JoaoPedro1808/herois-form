package com.example.herois

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvTextoInicial = findViewById<TextView>(R.id.tvTextoInicial)
        val btFormulario = findViewById<Button>(R.id.btFormulario)

        btFormulario.setOnClickListener {
            val continuar = Intent(this, Forms1::class.java)
            startActivity(continuar)
        }
    }
}