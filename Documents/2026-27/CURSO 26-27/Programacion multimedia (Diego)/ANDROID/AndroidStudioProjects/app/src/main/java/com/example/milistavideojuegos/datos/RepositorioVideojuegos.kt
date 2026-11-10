package com.example.milistavideojuegos.datos

import com.example.milistavideojuegos.modelo.Videojuego

interface RepositorioVideojuegos {

    fun poblar() {

    }

    fun nuevoVideojuego(v: Videojuego)
    fun actualizar(id: Int, v: Videojuego)
    fun borrar(id: Int)
    fun buscar(id: Int): Videojuego
    fun longitud(): Int

}