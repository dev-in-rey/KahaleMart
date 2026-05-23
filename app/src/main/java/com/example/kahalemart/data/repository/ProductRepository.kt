package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.Product

/**
 * Product Repository - Singleton single source of truth for app inventory
 * Location: app/src/main/java/com/example/kahalemart/data/repository/ProductRepository.kt
 */
object ProductRepository {

    private val products = mutableListOf<Product>()

    init {
        products.addAll(listOf(
            Product("Fresh Strawberries", "₱4.99", "per pack", "fruits"),
            Product("Fresh Avocados", "₱2.99", "each", "fruits"),
            Product("Organic Tomatoes", "₱3.49", "per lb", "vegetables"),
            Product("Farm Fresh Eggs", "₱5.49", "dozen", "vegetables"),
            Product("Artisan Bread", "₱4.49", "per loaf", "meat"),
            Product("Aged Cheese", "₱7.99", "per lb", "meat"),
            Product("Fresh Milk", "₱5.99", "1 gallon", "dairy"),
            Product("Orange Juice", "₱6.49", "1 liter", "dairy"),
            Product("Granola Bar", "₱3.99", "6-pack", "snacks"),
            Product("Mixed Nuts", "₱8.49", "per bag", "snacks")
        ))
    }

    fun getProducts(): List<Product> = products.toList()

    fun addProduct(product: Product) {
        products.add(0, product)
    }

    fun getProductCount(): Int = products.size
}
