package com.example.imc_ap2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editNome: EditText
    private lateinit var editPeso: EditText
    private lateinit var editAltura: EditText
    private lateinit var btnCalcular: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editNome = findViewById(R.id.editNome)
        editPeso = findViewById(R.id.editPeso)
        editAltura = findViewById(R.id.editAltura)
        btnCalcular = findViewById(R.id.btnCalcular)

        btnCalcular.setOnClickListener {
            val nome = editNome.text.toString()
            val peso = editPeso.text.toString().replace(",", ".")
            val altura = editAltura.text.toString().replace(",", ".")

            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra("nome", nome)
            intent.putExtra("peso", peso)
            intent.putExtra("altura", altura)
            startActivity(intent)
        }
    }
}