package com.example.kahalemart.screens.seller
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper
class SellerPresenter(val view: SellerContract.View) : SellerContract.Presenter {
    val model = SellerModel()
    var selectedImageUri: String = ""
    override fun loadInventory() {
        val products = model.getProducts()
        view.showInventory(products)
    }
    override fun onImagePlaceholderClicked() {
        view.openImagePicker()
    }
    override fun onImageSelected(uri: String) {
        selectedImageUri = uri
        view.showImagePreview(uri)
    }
    override fun onClearImageClicked() {
        selectedImageUri = ""
        view.clearImagePreview()
    }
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
        selectedImageUri = ""
        view.clearInputFields()
        view.clearImagePreview()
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
