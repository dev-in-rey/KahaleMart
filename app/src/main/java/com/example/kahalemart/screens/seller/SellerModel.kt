package com.example.kahalemart.screens.seller

import com.example.kahalemart.data.models.Product
import com.example.kahalemart.data.repository.ProductRepository

/**
 * Seller Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Interacts with ProductRepository to add and retrieve products.
 */
class SellerModel {

    /**
     * Get all products from the shared repository.
     */
    fun getProducts(): List<Product> = ProductRepository.getProducts()

    /**
     * Add a new product to the shared repository.
     * The product becomes immediately available on the Home screen.
     *
     * @param product The product to add
     */
    fun addProduct(product: Product) {
        ProductRepository.addProduct(product)
    }
}
