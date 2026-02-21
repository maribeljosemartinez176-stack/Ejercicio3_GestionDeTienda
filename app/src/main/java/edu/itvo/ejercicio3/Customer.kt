package edu.itvo.ejercicio3

class Customer(
    val id: String,
    val name: String,
    val email: String
) {
    private val orderHistory = mutableListOf<Order>()

    fun addOrder(order: Order) {
        orderHistory.add(order)
    }

    fun getOrderHistory(): List<Order> = orderHistory.toList()
}
