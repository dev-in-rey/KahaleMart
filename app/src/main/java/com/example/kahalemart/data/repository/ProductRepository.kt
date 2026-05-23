package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.Product

/**
 * Product Repository - Singleton single source of truth for app inventory
 * Location: app/src/main/java/com/example/kahalemart/data/repository/ProductRepository.kt
 *
 * Manages the product inventory globally.
 * Pre-populated with initial products.
 * New products added by the Seller screen appear here immediately
 * and are visible on the Home/Dashboard screen.
 */
object ProductRepository {

    // In-memory product storage (private to avoid JVM getter name clash)
    private val products = mutableListOf<Product>()

    init {
        // Pre-populate with initial inventory
        products.addAll(listOf(
            Product("Fresh Strawberries", "$4.99", "per pack", "fruits"),
            Product("Fresh Avocados", "$2.99", "each", "fruits"),
            Product("Organic Tomatoes", "$3.49", "per lb", "vegetables"),
            Product("Farm Fresh Eggs", "$5.49", "dozen", "vegetables"),
            Product("Artisan Bread", "$4.49", "per loaf", "meat"),
            Product("Aged Cheese", "$7.99", "per lb", "meat"),
            Product("Fresh Milk", "$5.99", "1 gallon", "dairy"),
            Product("Orange Juice", "$6.49", "1 liter", "dairy"),
            Product("Granola Bar", "$3.99", "6-pack", "snacks"),
            Product("Mixed Nuts", "$8.49", "per bag", "snacks")
        ))
    }

    /**
     * Get all products (copy of the list).
     */
    fun getProducts(): List<Product> = products.toList()

    /**
     * Add a new product to the inventory.
     * New products are added at the beginning of the list (most recent first).
     *
     * @param product The product to add
     */
    fun addProduct(product: Product) {
        products.add(0, product)
    }

    /**
     * Get the count of products in inventory.
     */
    fun getProductCount(): Int = products.size
}
