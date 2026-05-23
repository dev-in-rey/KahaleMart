package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Category
import com.example.kahalemart.data.models.Product

/**
 * Contract Interface for Dashboard/Home Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardContract.kt
 *
 * Defines the communication contract between View and Presenter
 * following the MVP architecture pattern.
 */
interface DashboardContract {

    /**
     * View Interface - Implemented by DashboardActivity
     * VIEW LAYER: Only UI-related methods, no business logic
     */
    interface View {
        // Display categories in horizontal RecyclerView (initial load)
        fun displayCategories(categories: List<Category>)

        // Display the full unfiltered product list
        fun displayProducts(products: List<Product>)

        // Display a filtered subset of products after a category is selected
        fun showFilteredProducts(products: List<Product>)

        // Update the visual selected/deselected state of category items
        // selectedCategoryId is null when no filter is active (all shown)
        fun updateSelectedCategoryUi(selectedCategoryId: String?)

        // Show message when a product card is clicked
        fun showProductClickMessage(message: String)

        // Show message when add-to-cart is clicked
        fun showAddToCartMessage(message: String)

        // Show message for navigation item selection
        fun showNavigationMessage(message: String)

        // Show general toast message
        fun showMessage(message: String)

        // Navigate to the Cart screen
        fun navigateToCart()
    }

    /**
     * Presenter Interface - Implemented by DashboardPresenter
     * PRESENTER LAYER: Business logic methods
     */
    interface Presenter {
        // Load initial data (categories and products)
        fun loadData()

        // Handle search bar text input
        fun onSearchInput(query: String)

        // Handle category chip click - toggles filter on/off
        fun onCategorySelected(categoryId: String)

        // Handle product card click
        fun onProductClicked(product: Product, position: Int)

        // Handle add-to-cart button click
        fun onAddToCartClicked(product: Product, position: Int)

        // Handle bottom navigation item selection
        fun onNavigationItemSelected(itemId: Int)
    }
}
