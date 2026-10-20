package com.example.aplicacionlista.datos

import com.example.aplicacionlista.modelo.Personaje

class ListaPersonajes : RepositorioPersonaje{
    private val lista: MutableList<Personaje> = mutableListOf() //Hace una lista Mutable (funciona igual que un Arraylist)

    override fun nuevoPersonaje(p: Personaje) {
        lista.add(p)
    }

    override fun actualizar(id: Int, p: Personaje) {
        lista[id] = p;
    }

    override fun borrar(id: Int) {
        lista.removeAt(id)
    }

    override fun buscar(id: Int): Personaje = lista[id]
    //{
    // return lista[id]
    // }



    override fun longitud(): Int {
        return lista.size
    }

}