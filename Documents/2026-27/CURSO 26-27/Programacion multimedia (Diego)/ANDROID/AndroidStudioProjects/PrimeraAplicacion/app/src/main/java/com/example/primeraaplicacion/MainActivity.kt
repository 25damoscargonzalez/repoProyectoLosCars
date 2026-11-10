package com.example.primeraaplicacion

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { //onCreate --> Es el sitio donde se prepara todo lo inicial
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main) //indica qué diseño XML mostrar.

        //findViewById --> busca los elementos del diseño (botones, textos).
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d("PATO", "Hola") //Log.d --> Mensajes para los logs

        /*
            var edad = 20
            edad = 21             // OK

            val nombre = "Óscar"
            nombre = "Ana"        // ERROR: val no se puede reasignar

            val boton = findViewById<Button>(R.id.button)
            boton.text = "Hola"   // OK: cambias una propiedad del botón, no la variable
         */

        //Diferentes declaraciones de tipos de valores (Button, <TextView>)
        val boton: Button = findViewById(R.id.button)
        val texto = findViewById<TextView>(R.id.textoArriba)
        var cadena: String? = "Hola" //Tipo nullable, puede ser null

        var cadena2 = if (cadena == "Hola") "Adios" else "Otra cosa"

        if (cadena == "Hola") {
            cadena2 = "Adios"
        } else {
            cadena2 = "Otra cosa"
        }

        when (cadena2) { //Como el switch de java (Cuando cadena2 sea "Adios"....)
            "Adios" -> {
                Log.d("PATO", "Decimos adios")
            }
            "Otra cosa" -> {
                Log.d("PATO", "Es otra cosa")
            }
            else -> {

            }
        }

        for (i in 0..100) { //0 al 100, si ponemos --> "0 until 100" seria del 0 al 99
            Log.d("EL FOR", "El número vale ${i + 1}") //${..} --> Sirve para meter valores dentro de un String
        }

        val lista: List<Int> = listOf(1, 2, 3) //Solo lectura
        Log.d("LISTA", "Elemento 0: ${lista[0]}")
        val lista2 = mutableListOf(1, 2, 3) //modificable
        lista2.add(4) //añadimos el 4
        lista2[0] = -7 //modificamos el elemento 0 por -7 en vez de 1

        Log.d("PATO", cadena?.lowercase() ?: "no hay valor")
        boton.setOnClickListener { //Si el boton
            Log.d("PATO", "Ouch!")
            texto.text = "No tocar" //modificamos la variable "texto"
        }

        diHola()
    }

    fun miFuncion(num1: Int, num2: Int = 9): Int { //num1 tipo Int, num2 tipo Int valor por defecto 9
                                                    //: Int --> Valor que devuelve
        return num1 + num2
    }

    fun diHola() {
        Log.d("FUNCION", "Hola")
        Log.d("FUNCION", miFuncion(2, 2).toString()) //Se pasa un 2, 2+2 = 4
        Log.d("FUNCION", miFuncion(2).toString()) //No se pasa valor en el num2, 2+9 = 11
    }
}