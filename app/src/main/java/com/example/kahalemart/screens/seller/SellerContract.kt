package com.example.kahalemart.screens.seller

import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination

/**
 * Contract Interface for Seller Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerContract.kt
 */
interface SellerContract {

    interface View {
        fun showInventory(products: List<Product>)
        fun clearInputFields()
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)

        // Image handling - View manages the Android gallery picker
        fun openImagePicker()
        fun showImagePreview(uri: String)
        fun clearImagePreview()
    }

    interface Presenter {
        fun loadInventory()

        // Accepts imageUri as a String (View passes it after gallery selection)
        fun onAddProductClicked(name: String, price: String, quantity: String, imageUri: String)

        // Called by View when user selects an image from gallery
        fun onImageSelected(uri: String)

        // Called by View when user taps "Remove Image"
        fun onClearImageClicked()

        // Called by View when user taps the image placeholder
        fun onImagePlaceholderClicked()

        fun onNavigationItemSelected(destination: NavDestination)
    }
}
