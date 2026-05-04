package com.example.herois

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Forms1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forms1)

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
}