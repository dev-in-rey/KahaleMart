package com.example.kahalemart.screens.seller
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination
interface SellerContract {
    interface View {
        fun showInventory(products: List<Product>)
        fun clearInputFields()
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)
        fun openImagePicker()
        fun showImagePreview(uri: String)
        fun clearImagePreview()
    }
    interface Presenter {
        fun loadInventory()
        fun onAddProductClicked(name: String, price: String, quantity: String, imageUri: String)
        fun onImageSelected(uri: String)
        fun onClearImageClicked()
        fun onImagePlaceholderClicked()
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
