package com.example.calculadora

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

//AppCompatActivity es de quien hereda (la hace una pantalla de Android)
//View.OnClickListener es la interfaz que te obliga a tener un método onClick
// Gracias a eso puedes pasar this como oyente de los botones.
class MainActivity : AppCompatActivity(), View.OnClickListener {

    //Crear objeto (VAL (VALOR) --> no se puede reasignar // VAR (VARIABLE) --> se puede cambiar el valor
    val calc = CalculadoraKt() //LO VINCULAMOS CON CalculadoraKt.kt

    //LATEINIT --> No le doy valor ahora, se lo doy luego
    lateinit var resultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Busca en el diseño el TextView con id textView y lo guarda en resultado.
        //A partir de aquí, resultado.text = "..." cambia lo que se ve arriba.
        resultado = findViewById(R.id.textView)

        //Crea una lista con los 17 botones, buscando cada uno por su id.
        val listaBotones = listOf<Button>( //Comas menos la ultima
            findViewById(R.id.bClear),
            findViewById(R.id.bDivision),
            findViewById(R.id.bMultiplicacion),
            findViewById(R.id.bResta),
            findViewById(R.id.bNum7),
            findViewById(R.id.bNum8),
            findViewById(R.id.bNum9),
            findViewById(R.id.bNum4),
            findViewById(R.id.bNum5),
            findViewById(R.id.bNum6),
            findViewById(R.id.bNum1),
            findViewById(R.id.bNum2),
            findViewById(R.id.bNum3),
            findViewById(R.id.bNum0),
            findViewById(R.id.bSuma),
            findViewById(R.id.bComa),
            findViewById(R.id.bIgual)
        )

        //Recorre la lista y le dice a cada botón: "cuando te pulsen, avisa a esta clase".
        // Ese aviso llega al método onClick.
        for (i in listaBotones) i.setOnClickListener(this)

    }

    override fun onClick(p0: View?) { //override fun --> sobreescribir
        when (p0?.id) { //NO ENTIENDOOOOOOOOOOOOOOOOOOOOOOOOOO, ? --> Nullable, puede ser null
            R.id.bNum1 -> {
                calc.meterNumero(1)
            }
            R.id.bNum2 -> {
                calc.meterNumero(2)
            }
            R.id.bNum3 -> {
                calc.meterNumero(3)
            }
            R.id.bNum4 -> {
                calc.meterNumero(4)
            }
            R.id.bNum5 -> {
                calc.meterNumero(5)
            }
            R.id.bNum6 -> {
                calc.meterNumero(6)
            }
            R.id.bNum7 -> {
                calc.meterNumero(7)
            }
            R.id.bNum8 -> {
                calc.meterNumero(8)
            }
            R.id.bNum9 -> {
                calc.meterNumero(9)
            }
            R.id.bNum0 -> {
                calc.meterNumero(0)
            }
            R.id.bSuma -> {
                calc.operacion('+')
            }
            R.id.bResta -> {
                calc.operacion('-')
            }
            R.id.bMultiplicacion -> {
                calc.operacion('*')
            }
            R.id.bDivision -> {
                calc.operacion('/')
            }
            R.id.bIgual -> {
                calc.igual()
            }
            R.id.bClear -> {
                calc.borrar()
            }
            R.id.bComa -> calc.meterComa()
        }
        Log.d("PANTALLA", calc.num2)
        resultado.text = calc.num2
    }


}