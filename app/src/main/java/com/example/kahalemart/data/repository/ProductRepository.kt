package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.Product

object ProductRepository {
    
    fun getFreshProducts(): List<Product> {
        return listOf(
            Product("Fresh Strawberries", "$4.99"),
            Product("Organic Tomatoes", "$3.49"),
            Product("Fresh Milk", "$2.99"),
            Product("Bananas", "$1.99"),
            Product("Carrots", "$1.49")
        )
    }
}
