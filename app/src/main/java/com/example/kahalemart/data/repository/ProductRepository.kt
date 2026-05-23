package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.Product

object ProductRepository {
    
    fun getFreshProducts(): List<Product> {
        return listOf(
            Product("Fresh Strawberries", "₱99.99"),
            Product("Organic Tomatoes", "₱50.49"),
            Product("Fresh Milk", "₱99.99"),
            Product("Bananas", "₱15.99"),
            Product("Carrots", "₱9.99")
        )
    }
}
