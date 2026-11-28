package com.example.controle

class Telephone(
    numero: Int,
    libelle: String,
    poids: Double,
    prix: Double,
    var tailleEcran: Double,
    var osVersion: String
) : Produit(numero, libelle, poids, prix) {

    override fun afficher() {
        super.afficher()
        println("Taille ecran : $tailleEcran, Version OS : $osVersion")
    }

    fun estNouveau(): Boolean {
        val version = osVersion.split(" ")[1].toInt()
        return version >= 14
    }
}

fun main() {
    val produits = ArrayList<Produit>()
    produits.add(Produit(1, "Clavier", 0.5, 80.0))
    produits.add(Telephone(2, "Samsung A55", 0.2, 350.0, 6.6, "Android 14"))
    produits.add(Telephone(3, "Redmi 9", 0.19, 90.0, 6.5, "Android 11"))

    val produit = produits.find { it.getPrice() > 100.0 }
    produit?.afficher()
}
