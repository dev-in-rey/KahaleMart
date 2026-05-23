package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Category
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination

/**
 * Contract Interface for Dashboard/Home Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardContract.kt
 */
interface DashboardContract {

    interface View {
        fun displayCategories(categories: List<Category>)
        fun displayProducts(products: List<Product>)
        fun showFilteredProducts(products: List<Product>)
        fun updateSelectedCategoryUi(selectedCategoryId: String?)
        fun showProductClickMessage(message: String)
        fun showAddToCartMessage(message: String)
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)
    }

    interface Presenter {
        fun loadData()
        fun refreshProducts()
        fun onSearchInput(query: String)
        fun onCategorySelected(categoryId: String)
        fun onProductClicked(product: Product, position: Int)
        fun onAddToCartClicked(product: Product, position: Int)
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
