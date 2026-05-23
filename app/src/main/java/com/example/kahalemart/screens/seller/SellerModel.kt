package com.example.kahalemart.screens.seller
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.data.repository.ProductRepository
class SellerModel {
    fun getProducts(): List<Product> = ProductRepository.getProducts()
    fun addProduct(product: Product) {
        ProductRepository.addProduct(product)
    }
}
