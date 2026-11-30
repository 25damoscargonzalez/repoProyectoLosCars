package com.example.practicarexamen.datos

import com.example.practicarexamen.modelo.Equipo
import com.example.practicarexamen.modelo.SuperHeroe
import com.example.practicarexamen.modelo.personaje

interface RepositorioSuperHeroe {
    //Aqui solamente crearemos metodos.

    fun poblar(){

        //Llamar al metodo

        nuevoSuperHeroe( s = SuperHeroe("Spiderman", personaje.Spiderman,"NuevaYork", Equipo.Callejeros) //No pone ni descripcion ni opinion
        )

        nuevoSuperHeroe( s = SuperHeroe("IronMan", personaje.Iroman,"NuevaYork", Equipo.Vengadores) //No pone ni descripcion ni opinion
        )

        nuevoSuperHeroe(
            s = SuperHeroe("Wolverine", personaje.Wolverine, "Japon", Equipo.XMEN) //No pone ni descripcion ni opinion
        )
    }

    fun nuevoSuperHeroe(s: SuperHeroe) //Crearemos un objeto de tipo SuperHeroe  (gracias a la clase creada anteriormente)
    fun eliminarSuperHeroe(id: Int)
    fun editarSuperHeroe(id: Int, s: SuperHeroe)
    fun buscarSuperHeroe(id: Int): SuperHeroe   //Devuelve un SuperHeroe
    fun longitud (): Int    //Devolvera un Int
}