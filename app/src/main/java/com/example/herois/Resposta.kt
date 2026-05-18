package com.example.herois

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Resposta : AppCompatActivity() {

    private val TAG1 = "Resposta"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resposta)
        Log.d(TAG1, "Oncreate Chamado")

        val tvRespostaFinal = findViewById<TextView>(R.id.tvRespostaFinal)
        val btReafazer = findViewById<Button>(R.id.btRefazer)
        val btRepositorio = findViewById<Button>(R.id.btRepositorio)
        val ivHeroisResposta = findViewById<ImageView>(R.id.ivHeroisResposta)

        val respostaFormulario1 = intent.getBooleanExtra("valor1", false)
        val respostaFormulario2 = intent.getBooleanExtra("valor2", false)
        val respostaFormulario3 = intent.getBooleanExtra("valor3", false)

        if (respostaFormulario1 && respostaFormulario2 && respostaFormulario3) {
            tvRespostaFinal.text = "O seu herói é o Pantera Negra!!"
            ivHeroisResposta.setImageResource(R.drawable.panteranegra)
        } else if (respostaFormulario1 && respostaFormulario2 && !respostaFormulario3) {
            tvRespostaFinal.text = "O seu herói é o Aquaman!!"
            ivHeroisResposta.setImageResource(R.drawable.aquaman)
        } else if (respostaFormulario1 && !respostaFormulario2 && respostaFormulario3) {
            tvRespostaFinal.text = "O seu herói é o Bat-Man!!"
            ivHeroisResposta.setImageResource(R.drawable.batman)
        } else if (respostaFormulario1 && !respostaFormulario2 && !respostaFormulario3) {
            tvRespostaFinal.text = "O seu herói é o Arqueiro Verde!!"
            ivHeroisResposta.setImageResource(R.drawable.arqueiroverde)
        } else if (!respostaFormulario1 && respostaFormulario2 && respostaFormulario3) {
            tvRespostaFinal.text = "O seu herói é o Ciborgue!!"
            ivHeroisResposta.setImageResource(R.drawable.ciborgue)
        } else if (!respostaFormulario1 && respostaFormulario2 && !respostaFormulario3) {
            tvRespostaFinal.text = "O seu herói é o Super-Man!!"
            ivHeroisResposta.setImageResource(R.drawable.superman)
        } else if (!respostaFormulario1 && !respostaFormulario2 && respostaFormulario3) {
            tvRespostaFinal.text = "O seu herói é o Homem-Formiga!!"
            ivHeroisResposta.setImageResource(R.drawable.homemformiga)
        } else {
            tvRespostaFinal.text = "O seu herói é o Justiceiro!!"
            ivHeroisResposta.setImageResource(R.drawable.justiceiro)
        }

        btReafazer.setOnClickListener {
            val refazer = Intent(this, MainActivity::class.java)
            startActivity(refazer)
        }

        btRepositorio.setOnClickListener {
            val repositorio = Intent(Intent.ACTION_VIEW,
            Uri.parse("https://github.com/JoaoPedro1808/herois-form"))
            startActivity(repositorio)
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