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

class Forms2 : AppCompatActivity() {

    private val TAG1 = "Form2"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forms2)
        Log.d(TAG1, "Oncreate Chamado")

        val tvPerguntaFormulario2 = findViewById<TextView>(R.id.tvPerguntaFormulario2)
        val btSimFormulario2 = findViewById<Button>(R.id.btSimFormulario2)
        val btNaoFormulario2 = findViewById<Button>(R.id.btNaoFormulario2)
        val valor1Recebido = intent.getBooleanExtra("valor1", false)

        btSimFormulario2.setOnClickListener {
            val simContinuar = Intent(this, Forms3::class.java)
            simContinuar.putExtra("valor1", valor1Recebido)
            simContinuar.putExtra("valor2", true)
            startActivity(simContinuar)
        }

        btNaoFormulario2.setOnClickListener {
            val naoContinuar = Intent(this, Forms3::class.java)
            naoContinuar.putExtra("valor1", valor1Recebido)
            naoContinuar.putExtra("valor2", false)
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