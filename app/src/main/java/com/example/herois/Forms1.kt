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

class Forms1 : AppCompatActivity() {

    private val TAG1 = "Form1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forms1)
        Log.d(TAG1, "Oncreate Chamado")

        val tvPerguntaFormulario1 = findViewById<TextView>(R.id.tvPerguntaFormulario1)
        val btSimFormulario1 = findViewById<Button>(R.id.btSimFormulario1)
        val btNaoFormulario1 = findViewById<Button>(R.id.btNaoFormulario1)

        btSimFormulario1.setOnClickListener {
            val simContinuar = Intent(this, Forms2::class.java)
            simContinuar.putExtra("valor1", true)
            startActivity(simContinuar)
        }

        btNaoFormulario1.setOnClickListener {
            val naoContinuar = Intent(this, Forms2::class.java)
            naoContinuar.putExtra("valor1", false)
            startActivity(naoContinuar)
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