package edu.itvo.ejercicio3
import android.os.Build
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.Assert.assertNotNull

class StoreSystemTest {

    private lateinit var productRepository: ProductRepository
    private lateinit var orderRepository: OrderRepository
    private lateinit var pricingService: OrderPricingService
    private lateinit var storeSystem: StoreSystem

    private lateinit var product1: Product
    private lateinit var product2: Product
    private lateinit var customer: Customer
    private lateinit var cart: Cart

    @Before
    fun setup() {

        productRepository = ProductRepositoryInMemory()
        orderRepository = OrderRepositoryInMemory()
        pricingService = OrderPricingService(listOf(IvaTax()))

        storeSystem = StoreSystem(
            productRepository,
            orderRepository,
            pricingService
        )

        product1 = Product("1", "Laptop", 1200.0, 10)
        product2 = Product("2", "Mouse", 25.0, 50)

        productRepository.save(product1)
        productRepository.save(product2)

        customer = Customer("1", "Ana López", "ana@test.com")

        cart = Cart()
    }

    @Test
    fun checkout_shouldCreateOrderSuccessfully() {

        cart.addProduct(product1, 1)
        cart.addProduct(product2, 2)

        val order = storeSystem.checkout(customer, cart)

        assertNotNull(order)
        assertEquals(1, orderRepository.findAll().size)
        assertEquals(1, customer.getOrderHistory().size)
        assertTrue(cart.getItems().isEmpty())
    }

    @Test(expected = IllegalStateException::class)
    fun checkout_shouldThrowException_whenStockIsInsufficient() {

        cart.addProduct(product1, 20)

        storeSystem.checkout(customer, cart)
    }

    @Test(expected = IllegalArgumentException::class)
    fun checkout_shouldThrowException_whenProductNotFound() {

        val fakeProduct = Product("99", "Fantasma", 100.0, 5)

        cart.addProduct(fakeProduct, 1)

        storeSystem.checkout(customer, cart)
    }

    @Test
    fun checkout_shouldReduceStock() {

        cart.addProduct(product1, 2)

        storeSystem.checkout(customer, cart)

        val updatedProduct = productRepository.findById("1")!!
        assertEquals(8, updatedProduct.getStock())
    }
}




