package edu.itvo.ejercicio3

class CategoryPromotion(
    private val discountPercentage: Double
) : Promotion {

    override fun apply(items: List<OrderItemDraft>, subtotal: Double): Double {
        return subtotal * discountPercentage
    }
}
