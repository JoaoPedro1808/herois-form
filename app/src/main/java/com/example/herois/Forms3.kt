package com.example.herois

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Forms3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forms3)

        val tvPerguntaFormulario3 = findViewById<TextView>(R.id.tvPerguntaFormulario3)
        val btSimFormulario3 = findViewById<Button>(R.id.btSimFormulario3)
        val btNaoFormulario3 = findViewById<Button>(R.id.btNaoFormulario3)

        val valor1Recebido = intent.getBooleanExtra("valor1", false)
        val valor2Recebido = intent.getBooleanExtra("valor2", false)

        btSimFormulario3.setOnClickListener {
            val simContinuar = Intent(this, Resposta::class.java)
            simContinuar.putExtra("valor1", valor1Recebido)
            simContinuar.putExtra("valor2", valor2Recebido)
            simContinuar.putExtra("valor3", true)
            startActivity(simContinuar)
        }

        btNaoFormulario3.setOnClickListener {
            val naoContinuar = Intent(this, Resposta::class.java)
            naoContinuar.putExtra("valor1", valor1Recebido)
            naoContinuar.putExtra("valor2", valor2Recebido)
            naoContinuar.putExtra("valor3", false)
            startActivity(naoContinuar)
        }
    }
}