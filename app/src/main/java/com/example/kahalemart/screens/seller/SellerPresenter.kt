package com.example.kahalemart.screens.seller

import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper

/**
 * Seller Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerPresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 * Handles:
 * - Input validation for the add product form
 * - Adding products to the shared ProductRepository
 * - Refreshing the inventory list
 * - Navigation via centralized helper
 *
 * No Android framework dependencies.
 */
class SellerPresenter(val view: SellerContract.View) : SellerContract.Presenter {

    val model = SellerModel()

    /**
     * Load current inventory from the repository and display it.
     */
    override fun loadInventory() {
        val products = model.getProducts()
        view.showInventory(products)
    }

    /**
     * Handle "Add Product" button click.
     *
     * Validation:
     * - Name must not be empty
     * - Price must not be empty and must be a valid positive number
     * - Quantity must not be empty and must be a valid positive integer
     *
     * On success:
     * - Creates a Product with formatted price and unit
     * - Adds it to ProductRepository (shared with Home screen)
     * - Clears the input fields
     * - Refreshes the inventory list
     * - Shows a success message
     *
     * @param name Product name from the form
     * @param price Price string from the form
     * @param quantity Quantity string from the form
     */
    override fun onAddProductClicked(name: String, price: String, quantity: String) {
        // Validate name
        if (name.trim().isEmpty()) {
            view.showMessage("Product name cannot be empty")
            return
        }

        // Validate price
        if (price.trim().isEmpty()) {
            view.showMessage("Price cannot be empty")
            return
        }

        val priceValue = price.trim().toDoubleOrNull()
        if (priceValue == null || priceValue <= 0) {
            view.showMessage("Please enter a valid price")
            return
        }

        // Validate quantity
        if (quantity.trim().isEmpty()) {
            view.showMessage("Quantity cannot be empty")
            return
        }

        val quantityValue = quantity.trim().toIntOrNull()
        if (quantityValue == null || quantityValue <= 0) {
            view.showMessage("Please enter a valid quantity")
            return
        }

        // Create the product
        val formattedPrice = "$" + String.format("%.2f", priceValue)
        val unitLabel = "x$quantityValue in stock"

        val product = Product(
            name = name.trim(),
            price = formattedPrice,
            unit = unitLabel,
            categoryId = "" // Seller products have no category by default
        )

        // Add to shared repository
        model.addProduct(product)

        // Clear form fields
        view.clearInputFields()

        // Refresh inventory display
        val updatedProducts = model.getProducts()
        view.showInventory(updatedProducts)

        // Show success message
        view.showMessage("Added: ${product.name}")
    }

    /**
     * Handle bottom navigation selection.
     */
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.SELLER
        )
    }
}
