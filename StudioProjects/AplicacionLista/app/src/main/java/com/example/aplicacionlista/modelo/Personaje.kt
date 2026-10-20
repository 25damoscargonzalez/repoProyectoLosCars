package com.example.aplicacionlista.modelo

data class Personaje(   //Crea el constructor y las variables directamente
    val nombre: String,     //Val te da solo getter y var Getter y Setter
    val ocupacion: String,
    val bando: String,
    var descripcion: String = "",
    var opinion : Int = 0
){

}