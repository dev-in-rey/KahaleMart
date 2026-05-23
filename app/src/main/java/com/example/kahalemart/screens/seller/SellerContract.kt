package com.example.kahalemart.screens.seller

import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination

/**
 * Contract Interface for Seller Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerContract.kt
 */
interface SellerContract {

    interface View {
        // Display the current inventory list
        fun showInventory(products: List<Product>)

        // Clear all input fields after successful addition
        fun clearInputFields()

        // Show a toast message
        fun showMessage(message: String)

        // Navigate via bottom nav
        fun navigateTo(destination: NavDestination)
    }

    interface Presenter {
        // Load current inventory on screen creation
        fun loadInventory()

        // Handle "Add Product" button click with form data
        fun onAddProductClicked(name: String, price: String, quantity: String)

        // Handle bottom navigation item selection
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
