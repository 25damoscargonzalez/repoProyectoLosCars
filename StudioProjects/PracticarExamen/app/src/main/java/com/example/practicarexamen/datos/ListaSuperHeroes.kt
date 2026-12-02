package com.example.practicarexamen.datos

import com.example.practicarexamen.modelo.SuperHeroe

class ListaSuperHeroes : RepositorioSuperHeroe{ //Implementamos la Interfaz
    private val Lista: MutableList<SuperHeroe> = mutableListOf()    //Variable lista de tipo mutable (lista) de Superheroes que sera igual a una lista

    override fun nuevoSuperHeroe(s: SuperHeroe) {
        Lista.add(s)
    }

    override fun eliminarSuperHeroe(id: Int) {
        Lista.removeAt(id)
    }

    override fun editarSuperHeroe(id: Int, s: SuperHeroe) {
        Lista[id] = s   //El que esta en la posicion id, sera reemplazado x otro SuperHeroe
    }

    override fun buscarSuperHeroe(id: Int): SuperHeroe {
        return Lista[id]    //El que se encuentra en la posicion de la lista
    }

    override fun longitud():Int {
        return Lista.size
    }
}