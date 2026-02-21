package edu.itvo.ejercicio3

interface OrderRepository {
    fun save(order: Order)
    fun findAll(): List<Order>
}
