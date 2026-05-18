package com.example.herois

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val TAG1 = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG1, "Oncreate Chamado")

        val tvTextoInicial = findViewById<TextView>(R.id.tvTextoInicial)
        val btFormulario = findViewById<Button>(R.id.btFormulario)

        btFormulario.setOnClickListener {
            val continuar = Intent(this, Forms1::class.java)
            startActivity(continuar)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG1, "OnStart Chamado")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG1, "OnResume Chamado")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG1, "OnPause Chamado")
    }
}