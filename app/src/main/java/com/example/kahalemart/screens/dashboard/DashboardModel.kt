package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Product
import com.example.kahalemart.data.repository.ProductRepository

/**
 * Dashboard Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardModel.kt
 *
 * Fetches products from the shared ProductRepository.
 */
class DashboardModel {

    fun getProducts(): List<Product> {
        return ProductRepository.getProducts()
    }
}
