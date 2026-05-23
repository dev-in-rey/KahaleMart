package com.example.kahalemart.screens.dashboard
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.NavDestination
interface DashboardContract {
    interface View {
        fun displayProducts(products: List<Product>)
        fun showFilteredProducts(products: List<Product>)
        fun showProductClickMessage(message: String)
        fun showAddToCartMessage(message: String)
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)
    }
    interface Presenter {
        fun loadData()
        fun refreshProducts()
        fun onSearchInput(query: String)
        fun onProductClicked(product: Product, position: Int)
        fun onAddToCartClicked(product: Product, position: Int)
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
