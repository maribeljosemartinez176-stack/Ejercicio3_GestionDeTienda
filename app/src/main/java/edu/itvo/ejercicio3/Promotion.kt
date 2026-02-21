package edu.itvo.ejercicio3

interface Promotion {
    fun apply(items: List<OrderItemDraft>, subtotal: Double): Double
}
