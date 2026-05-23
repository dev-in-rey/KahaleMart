package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Category
import com.example.kahalemart.data.models.Product

/**
 * Dashboard Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Provides mock data for the dashboard screen.
 * Each Product has a categoryId that maps to a Category.id for filtering.
 */
class DashboardModel {

    /**
     * Get list of product categories.
     * Each category has a stable id used as the filter key.
     */
    fun getCategories(): List<Category> {
        return listOf(
            Category("fruits",     "Fruits",     android.R.drawable.ic_menu_gallery),
            Category("vegetables", "Vegetables", android.R.drawable.ic_menu_crop),
            Category("meat",       "Meat",       android.R.drawable.ic_menu_compass),
            Category("dairy",      "Dairy",      android.R.drawable.ic_menu_day),
            Category("snacks",     "Snacks",     android.R.drawable.ic_menu_manage)
        )
    }

    /**
     * Get the full product list.
     * Every product carries a categoryId that matches one of the Category ids above.
     */
    fun getProducts(): List<Product> {
        return listOf(
            Product("Fresh Strawberries", "$4.99", "per pack",  "fruits"),
            Product("Fresh Avocados",     "$2.99", "each",      "fruits"),
            Product("Organic Tomatoes",   "$3.49", "per lb",    "vegetables"),
            Product("Farm Fresh Eggs",    "$5.49", "dozen",     "vegetables"),
            Product("Artisan Bread",      "$4.49", "per loaf",  "meat"),
            Product("Aged Cheese",        "$7.99", "per lb",    "meat"),
            Product("Fresh Milk",         "$5.99", "1 gallon",  "dairy"),
            Product("Orange Juice",       "$6.49", "1 liter",   "dairy"),
            Product("Granola Bar",        "$3.99", "6-pack",    "snacks"),
            Product("Mixed Nuts",         "$8.49", "per bag",   "snacks")
        )
    }

    /**
     * Filter products by category id.
     * Returns the full list when categoryId is null (no active filter).
     *
     * @param categoryId The id to filter by, or null to clear the filter
     * @param allProducts The complete unfiltered product list
     */
    fun filterByCategory(categoryId: String?, allProducts: List<Product>): List<Product> {
        if (categoryId == null) return allProducts
        return allProducts.filter { it.categoryId == categoryId }
    }

    /**
     * Filter products by search query, respecting an active category filter.
     *
     * @param query The search text
     * @param allProducts The complete unfiltered product list
     * @param activeCategoryId The currently selected category id, or null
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
