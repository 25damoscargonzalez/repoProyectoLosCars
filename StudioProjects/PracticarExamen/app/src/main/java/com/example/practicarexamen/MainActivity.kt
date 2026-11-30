package com.example.practicarexamen

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicarexamen.vista.ListaActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.bLista).setOnClickListener {
            val Intent = Intent(this, ListaActivity::class.java) //Le decimos que al darle a intent cree una actividad que desde aqui, te lleve a una clase
            startActivity(Intent) //Iniciamos la actividad
        }

        findViewById<Button>(R.id.bIrA).setOnClickListener {
            dialogoElegir()
        }
    }

    fun dialogoElegir(){
        val entrada = EditText(this)    //Crea un nuevo EditText
        entrada.inputType = InputType.TYPE_CLASS_NUMBER //Sirve para que se abra el teclado numerico y solo se admitan numeros
        entrada.hint = "numero SuperHeroe" //Ponemos como el placeHolder en Html

        AlertDialog.Builder(this)
            .setTitle("Introduce un numero para elegir un superHeroe")
            .setView(entrada)
            .setPositiveButton("Buscar"){ dialog, wichButton ->
                val num = entrada.text.toString().toInt()   //Importante poner el .text antes del toString() para no convertir todo el EditText
                val intent = Intent(this, SuperHeroeActivity::class.java)
                intent.putExtra("numero SuperHeroe", num)   //Le ponemos de putExtra el numero que se introduce
                startActivity(intent)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}