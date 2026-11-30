package com.example.practicarexamen

import android.os.Bundle
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicarexamen.datos.RepositorioSingleton

class SuperHeroeActivity : AppCompatActivity() {

    companion object{
        const val Numero_Superheroe = "numero SuperHeroe"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val idSuperHeroe = intent.extras?.getInt("numero SuperHeroe") ?:0   //Llegara el numero que le hemos peusto al Texto de dialogo
        enableEdgeToEdge()
        setContentView(R.layout.activity_superheroe)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val lista = RepositorioSingleton.instance.listaSuperHeroes  //Gurda toda la lista de SuperHeroes tal y como esta
        val superHeroe = lista.buscarSuperHeroe(idSuperHeroe)   //Gurda el superheroe que se encuentra en el id buscado

        findViewById<TextView>(R.id.nombreTxt).setText(superHeroe.nombre)

        val imagen = findViewById<ImageView>(R.id.imagen)
        val draw = AppCompatResources.getDrawable(this, superHeroe.personaje.imagen)

        imagen.setImageDrawable(draw)

        val ciudad = findViewById<TextView>(R.id.ciudadTxt)
        ciudad.setText(superHeroe.ciudad)

        val equipo = findViewById<TextView>(R.id.equipoTXT)
        equipo.setText(superHeroe.equipo.toString())

        val descripcion = findViewById<TextView>(R.id.descripcionTxt)
        descripcion.setText(superHeroe.descripcion)

        val rating = findViewById<RatingBar>(R.id.ratingBar)
        rating.rating = superHeroe.opinion.toFloat()
    }
}