package com.example.kahalemart.screens.seller

import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper

/**
 * Seller Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerPresenter.kt
 *
 * No Android framework dependencies.
 * Image URI is passed as a String from the View layer.
 */
class SellerPresenter(val view: SellerContract.View) : SellerContract.Presenter {

    val model = SellerModel()

    // Holds the currently selected image URI (empty if none)
    var selectedImageUri: String = ""

    override fun loadInventory() {
        val products = model.getProducts()
        view.showInventory(products)
    }

    /**
     * Called when user taps the image placeholder.
     * Instructs the View to open the gallery picker.
     */
    override fun onImagePlaceholderClicked() {
        view.openImagePicker()
    }

    /**
     * Called by the View after the user selects an image from the gallery.
     * Stores the URI and instructs the View to show the preview.
     */
    override fun onImageSelected(uri: String) {
        selectedImageUri = uri
        view.showImagePreview(uri)
    }

    /**
     * Called when user taps "Remove Image".
     * Clears the stored URI and instructs the View to reset the preview.
     */
    override fun onClearImageClicked() {
        selectedImageUri = ""
        view.clearImagePreview()
    }

    /**
     * Handle "Add Product" button click with validation.
     */
    override fun onAddProductClicked(name: String, price: String, quantity: String, imageUri: String) {
        if (name.trim().isEmpty()) {
            view.showMessage("Product name cannot be empty")
            return
        }

        if (price.trim().isEmpty()) {
            view.showMessage("Price cannot be empty")
            return
        }

        val priceValue = price.trim().toDoubleOrNull()
        if (priceValue == null || priceValue <= 0) {
            view.showMessage("Please enter a valid price")
            return
        }

        if (quantity.trim().isEmpty()) {
            view.showMessage("Quantity cannot be empty")
            return
        }

        val quantityValue = quantity.trim().toIntOrNull()
        if (quantityValue == null || quantityValue <= 0) {
            view.showMessage("Please enter a valid quantity")
            return
        }

        // Create product with ₱ currency and image URI
        val formattedPrice = "₱" + String.format("%.2f", priceValue)
        val unitLabel = "x$quantityValue in stock"

        val product = Product(
            name = name.trim(),
            price = formattedPrice,
            unit = unitLabel,
            categoryId = "",
            imageUri = imageUri
        )

        model.addProduct(product)

        // Reset form
        selectedImageUri = ""
        view.clearInputFields()
        view.clearImagePreview()

        // Refresh inventory
        val updatedProducts = model.getProducts()
        view.showInventory(updatedProducts)

        view.showMessage("Added: ${product.name}")
    }

    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.SELLER
        )
    }
}
