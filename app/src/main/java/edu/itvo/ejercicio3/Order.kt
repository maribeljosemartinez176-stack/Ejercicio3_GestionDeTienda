package edu.itvo.ejercicio3

import java.time.LocalDate
import java.time.LocalDateTime

class Order(
    val id: String,
    val customer: Customer,
    val items: List<OrderItem>,
    val date: LocalDateTime,
    val total: Double,
    var status: OrderStatus = OrderStatus.CREATED
)
