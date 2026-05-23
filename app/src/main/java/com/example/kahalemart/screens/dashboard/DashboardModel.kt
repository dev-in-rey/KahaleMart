package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Category
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.data.repository.ProductRepository

/**
 * Dashboard Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Fetches products from the shared ProductRepository (single source of truth).
 * Products added by the Seller screen are immediately available here.
 */
class DashboardModel {

    /**
     * Get list of product categories.
     */
    fun getCategories(): List<Category> {
        return listOf(
            Category("fruits", "Fruits", android.R.drawable.ic_menu_gallery),
            Category("vegetables", "Vegetables", android.R.drawable.ic_menu_crop),
            Category("meat", "Meat", android.R.drawable.ic_menu_compass),
            Category("dairy", "Dairy", android.R.drawable.ic_menu_day),
            Category("snacks", "Snacks", android.R.drawable.ic_menu_manage)
        )
    }

    /**
     * Get the full product list from the shared ProductRepository.
     * This includes any products added by the Seller screen.
     */
    fun getProducts(): List<Product> {
        return ProductRepository.getProducts()
    }

    /**
     * Filter products by category id.
     */
    fun filterByCategory(categoryId: String?, allProducts: List<Product>): List<Product> {
        if (categoryId == null) return allProducts
        return allProducts.filter { it.categoryId == categoryId }
    }

    /**
     * Filter products by search query, respecting an active category filter.
     */
    fun filterBySearch(
        query: String,
        allProducts: List<Product>,
        activeCategoryId: String?
    ): List<Product> {
        val categoryFiltered = filterByCategory(activeCategoryId, allProducts)
        if (query.isBlank()) return categoryFiltered
        return categoryFiltered.filter { it.name.contains(query, ignoreCase = true) }
    }
}
