package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Product

/**
 * Contract Interface for Dashboard Screen with Add/Remove/Dialog functionality
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardContract.kt
 * 
 * This interface defines the communication contract between View and Presenter
 * following the MVP architecture pattern.
 */
interface DashboardContract {
    
    /**
     * View Interface - Implemented by DashboardActivity
     * Defines what the View (Activity) must implement
     * VIEW LAYER: Only UI-related methods, no business logic
     */
    interface View {
        // Display the list of products in the ListView
        fun displayProducts(products: List<Product>)
        
        // Show a message when a product is clicked (using reusable extension)
        fun showProductClickMessage(productName: String)
        
        // Show a message when a product is long-clicked (using reusable extension)
        fun showProductLongClickMessage(productName: String)
        
        // Show a message when a product is added (using reusable extension)
        fun showProductAddedMessage(productName: String)
        
        // Show a message when a product is removed (using reusable extension)
        fun showProductRemovedMessage(productName: String)
        
        // Show error message for invalid input (using reusable extension)
        fun showErrorMessage(message: String)
        
        // Update the ListView adapter with new data
        fun updateProductList(products: List<Product>)
        
        // Show custom dialog with input fields for adding a product
        fun showAddProductDialog()
        
        // Show confirmation dialog before removing a product
        fun showRemoveConfirmationDialog(product: Product, position: Int)
    }
    
    /**
     * Presenter Interface - Implemented by DashboardPresenter
     * Defines what the Presenter must implement
     * PRESENTER LAYER: Business logic methods
     */
    interface Presenter {
        // Load products from the Model
        fun loadProducts()
        
        // Handle product item click event
        fun onProductItemClicked(product: Product, position: Int)
        
        // Handle product item long click event
        fun onProductItemLongClicked(product: Product, position: Int)
        
        // Handle add new product button click (shows dialog with input fields)
        fun onAddProductClicked()
        
        // Handle confirmed addition with user input (after user clicks "ADD" in dialog)
        fun onAddProductConfirmed(productName: String, productPrice: String)
        
        // Handle remove product button click (shows dialog first)
        fun onRemoveProductClicked(product: Product, position: Int)
        
        // Handle confirmed removal (after user clicks "Yes" in dialog)
        fun onRemoveProductConfirmed(product: Product, position: Int)
    }
}
