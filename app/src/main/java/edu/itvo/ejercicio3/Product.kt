package edu.itvo.ejercicio3

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    private var stock: Int
) {

    fun hasStock(quantity: Int): Boolean {
        return stock >= quantity
    }

    fun reduceStock(quantity: Int) {
        if (!hasStock(quantity)) {
            throw IllegalStateException("Stock insuficiente para $name")
        }
        stock -= quantity
    }

    fun getStock(): Int = stock
}

