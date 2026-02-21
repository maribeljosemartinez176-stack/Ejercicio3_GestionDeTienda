package edu.itvo.ejercicio3

data class OrderItem(
    val product: Product,
    val quantity: Int,
    val unitPrice: Double
) {
    fun getSubtotal(): Double = unitPrice * quantity
}
