package edu.itvo.ejercicio3

class ProductRepositoryInMemory : ProductRepository {

    private val products = mutableMapOf<String, Product>()

    override fun findById(id: String): Product? {
        return products[id]
    }
    override fun findAll(): List<Product> {
        return products.values.toList()
    }
    override fun save(product: Product) {
        products[product.id] = product
    }
}
