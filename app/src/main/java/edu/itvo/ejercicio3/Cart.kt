package edu.itvo.ejercicio3

class Cart {

    private val items = mutableListOf<OrderItemDraft>()

    fun addProduct(product: Product, quantity: Int) {
        items.add(OrderItemDraft(product, quantity))
    }

    fun getItems(): List<OrderItemDraft> = items.toList()

    fun clear() {
        items.clear()
    }
}
