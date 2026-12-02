package com.example.practicarexamen.vista

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import com.example.practicarexamen.R
import com.example.practicarexamen.SuperHeroeActivity
import com.example.practicarexamen.datos.RepositorioSingleton
import com.example.practicarexamen.modelo.personaje
import java.util.zip.Inflater


/*¡¡¡¡ IMPORTANTE !!!!
* RecyclerView SIRVE PARA MOSTRAR LISTAS GRANDES O DESPLAZABLES DE ELEMENTOSS*/
class AdaptarLista (val contexto : Context): RecyclerView.Adapter<AdaptarLista.CrearItems>(){

    val lista = RepositorioSingleton.instance.listaSuperHeroes;
    val inflater = contexto.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
    //Queremos inflar la lista para que haya tantas tarjetas como objetos en la lista

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AdaptarLista.CrearItems {
        //Ahora vamos a inflar la lista
        val vista = inflater.inflate(R.layout.tarjeta_superheroe, parent, false)
        return CrearItems(vista, contexto)
    }

    override fun onBindViewHolder(holder: AdaptarLista.CrearItems, position: Int) {
        //Vamos a rellenar las tarjetas
        val superHeroe = lista.buscarSuperHeroe(position)
        holder.itemView.findViewById<TextView>(R.id.txtNombre).text = superHeroe.nombre
        holder.itemView.findViewById<TextView>(R.id.txtCiudad).text = superHeroe.ciudad
        holder.itemView.findViewById<TextView>(R.id.txtEquipo).text = superHeroe.equipo.toString()
        val draw = AppCompatResources.getDrawable(contexto, superHeroe.personaje.imagen)
        holder.itemView.findViewById<ImageView>(R.id.Imagen).setImageDrawable(draw)

        holder.itemView.findViewById<TextView>(R.id.txtDescripcion).text = superHeroe.descripcion
    }

    override fun getItemCount(): Int {
        return lista.longitud()
    }

    class CrearItems(itemView:View, val contexto:Context): RecyclerView.ViewHolder(itemView){   //Esto se crea unica y exclusivamente xq al darle click en una tarjeta, queremos que nos lleve a la pagina de dicha tarjeta     //ES UNA CLASE, NO UN METODO
        init {
            val layout = itemView.findViewById<LinearLayout>(R.id.base_tarjeta)
            layout.setOnClickListener {
                val position = bindingAdapterPosition
                val intent = Intent(contexto, SuperHeroeActivity::class.java)
                intent.putExtra("numero SuperHeroe", position)
                contexto.startActivity(intent)
            }
        }
    }

}