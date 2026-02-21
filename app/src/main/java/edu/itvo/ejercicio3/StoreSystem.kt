package edu.itvo.ejercicio3
import android.os.Build
import androidx.annotation.RequiresApi
import edu.itvo.ejercicio3.OrderStatus
import java.time.LocalDateTime
import java.time.LocalDate
import java.time.LocalDateTime.now
import java.util.UUID

class StoreSystem(
    private val productRepository: ProductRepository,
    private val orderRepository: OrderRepository,
    private val pricingService: OrderPricingService
) {

    fun checkout(customer: Customer, cart: Cart): Order {

        val draftItems = cart.getItems()

        // Verificar stock
        draftItems.forEach {
            val product = productRepository.findById(it.product.id)
                ?: throw IllegalArgumentException("Producto no encontrado")

            if (!product.hasStock(it.quantity)) {
                throw IllegalStateException("Stock insuficiente")
            }
        }

        // Reducir stock
        draftItems.forEach {
            val product = productRepository.findById(it.product.id)!!
            product.reduceStock(it.quantity)
            productRepository.save(product)
        }

        val orderItems = draftItems.map {
            OrderItem(it.product, it.quantity, it.product.price)
        }

        val total = pricingService.calculateTotal(draftItems)

        val order = Order(
            id = java.util.UUID.randomUUID().toString(),
            customer = customer,
            items = orderItems,
            date = LocalDateTime.now(),
            total = total
        )

        customer.addOrder(order)

        orderRepository.save(order)

        cart.clear()

        return order
    }
}
