package com.example.aplicacionlista.datos

import com.example.aplicacionlista.modelo.Personaje

interface RepositorioPersonaje {

    fun poblar(){
        nuevoPersonaje(
            p = Personaje("Alvaro", "Informático", "")
        )
    }

    fun nuevoPersonaje(p: Personaje)
    fun actualizar(id: Int, p: Personaje)
    fun borrar(id: Int)
    fun buscar(id: Int): Personaje //Que devuelva un Personaje
    fun longitud(): Int



}