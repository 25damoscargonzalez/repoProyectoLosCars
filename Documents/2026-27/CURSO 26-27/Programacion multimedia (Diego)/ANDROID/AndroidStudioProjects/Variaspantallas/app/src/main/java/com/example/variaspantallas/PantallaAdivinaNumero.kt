package com.example.variaspantallas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PantallaAdivinaNumero : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pantalla_adivina_numero)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val numero = intent.extras?.getString("numero")

        findViewById<Button>(R.id.BotonSuerte).setOnClickListener {
            val AdivinaNumero = findViewById<EditText>(R.id.AdivinaNumero).text.toString()

            if (numero != null) {
                if (numero > AdivinaNumero) {
                    findViewById<TextView>(R.id.Resultado).text = "El numero a adivinar es MAYOR al que has añadido"
                } else if (numero < AdivinaNumero) {
                    findViewById<TextView>(R.id.Resultado).text = "El numero a adivinar es MENOR al que has añadido"
                } else {
                    findViewById<TextView>(R.id.Resultado).text = "CORRECTO!!!!!!!!"
                }
            }

        }



    }
}