package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Product

/**
 * Dashboard Model - Data Layer with Add/Remove functionality
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardModel.kt
 * 
 * This class is part of the MODEL layer in MVP architecture.
 * It manages the data and provides methods to manipulate the product list.
 * Responsible for:
 * - Fetching data
 * - Adding new items
 * - Removing items
 * - Maintaining the current state of the product list
 */
class DashboardModel {
    
    // Mutable list to store products (allows add/remove operations)
    private val productList = mutableListOf<Product>()
    
    // Counter for generating unique product IDs
    private var productCounter = 0
    
    /**
     * Initialize the product list with sample data
     * This is called when the screen first loads
     */
    init {
        // Load initial products from repository
        productList.addAll(listOf(
            Product("Fresh Strawberries", "₱4.99"),
            Product("Organic Tomatoes", "₱3.49"),
            Product("Fresh Milk", "₱2.99"),
            Product("Bananas", "₱1.99"),
            Product("Carrots", "₱1.49")
        ))
        productCounter = productList.size
    }
    
    /**
     * Get all products
     * Returns a copy of the list to prevent external modification
     * 
     * @return List of Product objects
     */
    fun getProducts(): List<Product> {
        return productList.toList()
    }
    
    /**
     * Add a new product to the list with user-provided name and price
     * MODEL LAYER: Data manipulation logic
     * 
     * @param name The product name entered by the user
     * @param price The product price entered by the user (already formatted)
     * @return The newly created Product
     */
    fun addProduct(name: String, price: String): Product {
        val newProduct = Product(name, "₱$price")
        productList.add(newProduct)
        return newProduct
    }
    
    /**
     * Remove a product from the list at the specified position
     * MODEL LAYER: Data manipulation logic
     * 
     * @param position The position of the product to remove
     * @return The removed Product, or null if position is invalid
     */
    fun removeProduct(position: Int): Product? {
        return if (position >= 0 && position < productList.size) {
            productList.removeAt(position)
        } else {
            null
        }
    }
    
    /**
     * Helper extension function to format Double to 2 decimal places
     */
    private fun Double.format(digits: Int) = "%.${digits}f".format(this)
}
