package com.example.kahalemart.screens.dashboard
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.data.repository.ProductRepository
class DashboardModel {
    fun getProducts(): List<Product> {
        return ProductRepository.getProducts()
    }
}
