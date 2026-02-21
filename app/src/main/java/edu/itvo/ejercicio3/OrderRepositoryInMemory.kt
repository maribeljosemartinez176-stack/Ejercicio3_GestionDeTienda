package edu.itvo.ejercicio3

class OrderRepositoryInMemory : OrderRepository {

    private val orders = mutableListOf<Order>()

    override fun save(order: Order) {
        orders.add(order)
    }

    override fun findAll(): List<Order> {
        return orders.toList()
    }
}
