package edu.itvo.ejercicio3

class OrderPricingService(
    private val taxes: List<Tax>
) {

    fun calculateTotal(items: List<OrderItemDraft>): Double {

        val subtotal = items.sumOf { it.product.price * it.quantity }

        val totalTaxes = taxes.sumOf { it.calculate(subtotal) }

        return subtotal + totalTaxes
    }
}
