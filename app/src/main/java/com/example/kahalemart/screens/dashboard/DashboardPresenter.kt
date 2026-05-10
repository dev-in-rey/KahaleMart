package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Product

/**
 * Dashboard Presenter - Business Logic Layer with Dialog and Long-Click functionality
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardPresenter.kt
 * 
 * This class is part of the PRESENTER layer in MVP architecture.
 * It handles all business logic and acts as a mediator between View and Model.
 * 
 * RESPONSIBILITIES:
 * - Receives user actions from the View
 * - Processes business logic
 * - Validates user input
 * - Calls Model for data operations
 * - Updates the View with results
 * - Decides when to show dialogs
 */
class DashboardPresenter(val view: DashboardContract.View) : DashboardContract.Presenter {
    
    // Model instance - manages data
    val model = DashboardModel()
    
    /**
     * Load products from Model and pass to View
     * PRESENTER LAYER: Coordinates between Model and View
     * 
     * Called when the screen first loads
     */
    override fun loadProducts() {
        // Get products from Model (data layer)
        val products = model.getProducts()
        
        // Pass products to View (UI layer) for display
        view.displayProducts(products)
    }
    
    /**
     * Handle product item click event
     * PRESENTER LAYER: Business logic for normal clicks
     * 
     * @param product The product that was clicked
     * @param position The position of the item in the list
     */
    override fun onProductItemClicked(product: Product, position: Int) {
        // Business logic: Show a message with the product name
        // Uses reusable Toast extension from KotlinExtensions.kt
        view.showProductClickMessage("Pressed: ${product.name}")
    }
    
    /**
     * Handle product item long click event
     * PRESENTER LAYER: Business logic for long clicks
     * 
     * @param product The product that was long-clicked
     * @param position The position of the item in the list
     */
    override fun onProductItemLongClicked(product: Product, position: Int) {
        // Business logic: Show a different message for long click
        // Uses reusable Toast extension from KotlinExtensions.kt
        view.showProductLongClickMessage("Long pressed: ${product.name}")
    }
    
    /**
     * Handle add product button click
     * PRESENTER LAYER: Business logic for initiating addition
     * 
     * This method shows a custom dialog with input fields
     * for product name and price
     */
    override fun onAddProductClicked() {
        // Business logic: Show custom dialog with input fields
        view.showAddProductDialog()
    }
    
    /**
     * Handle confirmed addition with user input
     * PRESENTER LAYER: Business logic for actual addition with validation
     * 
     * This method is called after the user enters product details and clicks "ADD"
     * 
     * VALIDATION:
     * - Product name must not be empty
     * - Product price must not be empty
     * - Product price must be a valid number
     * 
     * @param productName The name entered by the user
     * @param productPrice The price entered by the user
     */
    override fun onAddProductConfirmed(productName: String, productPrice: String) {
        // BUSINESS LOGIC: Validate input
        
        // Check if name is empty
        if (productName.trim().isEmpty()) {
            view.showErrorMessage("Product name cannot be empty")
            return
        }
        
        // Check if price is empty
        if (productPrice.trim().isEmpty()) {
            view.showErrorMessage("Product price cannot be empty")
            return
        }
        
        // Validate price is a valid number
        val priceValue = productPrice.trim().toDoubleOrNull()
        if (priceValue == null || priceValue <= 0) {
            view.showErrorMessage("Please enter a valid price")
            return
        }
        
        // Format price with $ symbol
        val formattedPrice = "${String.format("%.2f", priceValue)}"
        
        // Add product through Model with user input
        val newProduct = model.addProduct(productName.trim(), formattedPrice)
        
        // Get updated list from Model
        val updatedProducts = model.getProducts()
        
        // Update View with new list
        view.updateProductList(updatedProducts)
        
        // Show success message using reusable Toast extension
        view.showProductAddedMessage("Added: ${newProduct.name}")
    }
    
    /**
     * Handle remove product button click
     * PRESENTER LAYER: Business logic for initiating removal
     * 
     * This method DOES NOT remove the product immediately.
     * Instead, it tells the View to show a confirmation dialog.
     * 
     * @param product The product to remove
     * @param position The position of the product in the list
     */
    override fun onRemoveProductClicked(product: Product, position: Int) {
        // Business logic: Show confirmation dialog before removing
        // This prevents accidental deletions
        view.showRemoveConfirmationDialog(product, position)
    }
    
    /**
     * Handle confirmed removal (called after user clicks "Yes" in dialog)
     * PRESENTER LAYER: Business logic for actual removal
     * 
     * This method is called ONLY after the user confirms removal in the dialog.
     * 
     * @param product The product to remove
     * @param position The position of the product in the list
     * 
     * This method:
     * 1. Calls Model to remove the product
     * 2. Gets the updated product list
     * 3. Tells View to update the ListView
     * 4. Shows a success message using reusable Toast extension
     */
    override fun onRemoveProductConfirmed(product: Product, position: Int) {
        // Remove product through Model
        val removedProduct = model.removeProduct(position)
        
        if (removedProduct != null) {
            // Get updated list from Model
            val updatedProducts = model.getProducts()
            
            // Update View with new list
            view.updateProductList(updatedProducts)
            
            // Show success message using reusable Toast extension
            view.showProductRemovedMessage("Removed: ${removedProduct.name}")
        }
    }
}
