package com.example.imc_ap2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class ResultadoActivity : AppCompatActivity() {

    private lateinit var textNome: TextView
    private lateinit var textClassificacao: TextView
    private lateinit var textImc: TextView
    private lateinit var textPeso: TextView
    private lateinit var textAltura: TextView
    private lateinit var btnVoltar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        textNome = findViewById(R.id.textNome)
        textClassificacao = findViewById(R.id.textClassificacao)
        textImc = findViewById(R.id.textImc)
        textPeso = findViewById(R.id.textPeso)
        textAltura = findViewById(R.id.textAltura)
        btnVoltar = findViewById(R.id.btnVoltar)

        val nome = intent.getStringExtra("nome") ?: ""
        val peso = intent.getStringExtra("peso")?.toDoubleOrNull() ?: 0.0
        val altura = intent.getStringExtra("altura")?.toDoubleOrNull() ?: 0.0

        val alturaEmMetros = altura / 100
        val imc = peso / (alturaEmMetros * alturaEmMetros)

        val classificacao = when {
            imc < 18.5 -> "Magreza leve"
            imc < 25 -> "Peso normal"
            imc < 30 -> "Sobrepeso"
            imc < 35 -> "Obesidade grau I"
            imc < 40 -> "Obesidade grau II"
            else -> "Obesidade grau III"
        }

        val imcFormatado = String.format(Locale("pt", "BR"), "%.2f", imc)
        val pesoFormatado = String.format(Locale.US, "%.1f", peso)
        val alturaFormatada = String.format(Locale.US, "%.1f", altura)

        textNome.text = nome
        textClassificacao.text = classificacao
        textImc.text = "Seu IMC $imcFormatado"
        textPeso.text = "Seu Peso $pesoFormatado"
        textAltura.text = "Sua Altura $alturaFormatada"

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}