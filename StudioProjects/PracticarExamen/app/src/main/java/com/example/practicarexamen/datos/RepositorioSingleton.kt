package com.example.practicarexamen.datos

class RepositorioSingleton private constructor(){

    companion object{   //Sirve para llamar al metodo de una clase sin que haga falta tener que crear un objeto constantemente y que afecte a todos los objetos de la clase
        val instance = RepositorioSingleton()
    }

    internal val listaSuperHeroes: RepositorioSuperHeroe = ListaSuperHeroes()   //La variable sera de tipo Repositorio y sera igual a la lista
    //Cuidado, poner Repositorio... no RepositorioSingleton

    init {
        listaSuperHeroes.poblar()
    }

}

