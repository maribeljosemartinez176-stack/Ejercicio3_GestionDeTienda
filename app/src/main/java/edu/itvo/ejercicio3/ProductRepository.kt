package edu.itvo.ejercicio3

interface ProductRepository {
    fun findById(id: String): Product?
    fun save(product: Product)
    fun findAll(): List<Product>
}
