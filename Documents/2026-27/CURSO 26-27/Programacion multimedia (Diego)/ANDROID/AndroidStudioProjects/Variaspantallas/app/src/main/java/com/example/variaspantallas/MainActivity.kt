package com.example.variaspantallas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        findViewById<Button>(R.id.Boton1).setOnClickListener {
            //ABRIR PANTALLA 2 --> intent (intencion) --> QUIERO ABRIR OTRA COSA --> Declarar la intencion
            val intencion: Intent = Intent(this, PantallaDos::class.java) //this = Abrir la pantalla desde aqui,
                                                                                                // PantallaDos::class.java =  abre el codigo ejecutable de esta clase
            val nombre = findViewById<EditText>(R.id.editTextText).text.toString()
            intencion.putExtra("nombre", nombre)

            //Ejecutar la intencion
            this.startActivity(intencion)

        }

        findViewById<Button>(R.id.Boton2).setOnClickListener {
            //ABRIR PANTALLA 3
            val intencion2: Intent = Intent(this, PantallaAdivinaNumero::class.java)
            val numero = findViewById<EditText>(R.id.añadeNumero).text.toString()

            intencion2.putExtra("numero", numero)
            this.startActivity(intencion2)
        }

    }
}