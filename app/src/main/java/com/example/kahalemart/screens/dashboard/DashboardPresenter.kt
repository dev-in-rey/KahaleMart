package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Product
import com.example.kahalemart.data.repository.CartRepository
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper

/**
 * Dashboard Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardPresenter.kt
 *
 * Reads products from ProductRepository (single source of truth).
 * Supports search filtering only (categories removed).
 */
class DashboardPresenter(val view: DashboardContract.View) : DashboardContract.Presenter {

    val model = DashboardModel()

    var allProducts: List<Product> = emptyList()
    var currentSearchQuery: String = ""

    override fun loadData() {
        allProducts = model.getProducts()
        view.displayProducts(allProducts)
    }

    override fun refreshProducts() {
        allProducts = model.getProducts()
        applyFilters()
    }

    override fun onSearchInput(query: String) {
        currentSearchQuery = query
        applyFilters()
    }

    override fun onProductClicked(product: Product, position: Int) {
        view.showProductClickMessage("${product.name} — ${product.price}")
    }

    override fun onAddToCartClicked(product: Product, position: Int) {
        CartRepository.addToCart(product)
        view.showAddToCartMessage("Added ${product.name} to cart")
    }

    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.HOME
        )
    }

    fun applyFilters() {
        val filtered = if (currentSearchQuery.isBlank()) {
            allProducts
        } else {
            allProducts.filter { it.name.contains(currentSearchQuery, ignoreCase = true) }
        }
        view.showFilteredProducts(filtered)
    }
}
