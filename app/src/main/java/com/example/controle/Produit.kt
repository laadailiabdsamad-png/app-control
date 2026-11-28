package com.example.controle

open class Produit(
    var numero: Int,
    var libelle: String,
    var poids: Double,
    var prix: Double
) {

    open fun afficher() {
        println("Numero : $numero, Libelle : $libelle, Poids : $poids, Prix : $prix")
    }

    fun getPrice(): Double {
        return prix
    }
}
