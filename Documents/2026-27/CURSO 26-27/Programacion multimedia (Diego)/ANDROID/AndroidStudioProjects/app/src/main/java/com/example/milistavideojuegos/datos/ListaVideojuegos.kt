package com.example.milistavideojuegos.datos

import com.example.milistavideojuegos.modelo.Videojuego

class ListaVideojuegos : RepositorioVideojuegos{

    private val listaVideojuegos: MutableList<Videojuego> = mutableListOf()

    override fun nuevoVideojuego(v: Videojuego) {
        listaVideojuegos.add(v)
    }

    override fun actualizar(id: Int, v: Videojuego) {
        listaVideojuegos[id] = v
    }

    override fun borrar(id: Int) {
        listaVideojuegos.removeAt(id)
    }

    override fun buscar(id: Int): Videojuego {
        return listaVideojuegos[id]
    }

    override fun longitud(): Int {
        return listaVideojuegos.size
    }
}