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
 * When the user returns from the Seller screen, refreshProducts() is called
 * from onResume to pick up any newly added products.
 */
class DashboardPresenter(val view: DashboardContract.View) : DashboardContract.Presenter {

    val model = DashboardModel()

    var allProducts: List<Product> = emptyList()
    var activeCategoryId: String? = null
    var currentSearchQuery: String = ""

    override fun loadData() {
        val categories = model.getCategories()
        view.displayCategories(categories)

        allProducts = model.getProducts()
        view.displayProducts(allProducts)
        view.updateSelectedCategoryUi(null)
    }

    /**
     * Refresh products from the repository.
     * Called from Activity's onResume to pick up products added by the Seller.
     */
    override fun refreshProducts() {
        allProducts = model.getProducts()
        applyFilters()
    }

    override fun onSearchInput(query: String) {
        currentSearchQuery = query
        applyFilters()
    }

    override fun onCategorySelected(categoryId: String) {
        activeCategoryId = if (activeCategoryId == categoryId) null else categoryId
        view.updateSelectedCategoryUi(activeCategoryId)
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
        val result = model.filterBySearch(currentSearchQuery, allProducts, activeCategoryId)
        view.showFilteredProducts(result)
    }
}
