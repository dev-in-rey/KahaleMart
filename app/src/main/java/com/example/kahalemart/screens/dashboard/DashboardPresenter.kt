package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.R
import com.example.kahalemart.data.models.Category
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.data.repository.CartRepository

/**
 * Dashboard Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardPresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 *
 * State managed here:
 * - allProducts: the full unfiltered product list (source of truth)
 * - activeCategoryId: the currently selected category filter (null = no filter)
 * - currentSearchQuery: the current search text
 *
 * Filtering strategy:
 *   category filter → search filter → display
 * Both filters are always applied together so they compose correctly.
 */
class DashboardPresenter(val view: DashboardContract.View) : DashboardContract.Presenter {

    val model = DashboardModel()

    // Full product list cached on first load
    var allProducts: List<Product> = emptyList()

    // Currently active category filter (null = show all)
    var activeCategoryId: String? = null

    // Current search query
    var currentSearchQuery: String = ""

    /**
     * Load initial categories and products from Model.
     * Called once when the screen is created.
     */
    override fun loadData() {
        val categories = model.getCategories()
        view.displayCategories(categories)

        allProducts = model.getProducts()
        view.displayProducts(allProducts)

        // Ensure no category appears selected on first load
        view.updateSelectedCategoryUi(null)
    }

    /**
     * Handle search bar input.
     * Applies the search on top of any active category filter.
     *
     * @param query Text entered by the user
     */
    override fun onSearchInput(query: String) {
        currentSearchQuery = query
        applyFilters()
    }

    /**
     * Handle category chip click.
     *
     * Toggle behaviour:
     * - Clicking an unselected category activates it as the filter.
     * - Clicking the already-selected category clears the filter (shows all).
     *
     * @param categoryId The id of the tapped category
     */
    override fun onCategorySelected(categoryId: String) {
        // Toggle: deselect if already active, otherwise select
        activeCategoryId = if (activeCategoryId == categoryId) null else categoryId

        // Tell the View which category (if any) should look selected
        view.updateSelectedCategoryUi(activeCategoryId)

        // Re-apply both filters and push result to View
        applyFilters()
    }

    /**
     * Handle product card click.
     */
    override fun onProductClicked(product: Product, position: Int) {
        view.showProductClickMessage("${product.name} — ${product.price}")
    }

    /**
     * Handle add-to-cart button click.
     */
    override fun onAddToCartClicked(product: Product, position: Int) {
        CartRepository.addToCart(product)
        view.showAddToCartMessage("Added ${product.name} to cart")
    }

    /**
     * Handle bottom navigation item selection.
     */
    override fun onNavigationItemSelected(itemId: Int) {
        when (itemId) {
            R.id.nav_home -> { /* Already on home */ }
            R.id.nav_cart -> view.navigateToCart()
            else -> {
                val label = when (itemId) {
                    R.id.nav_categories -> "Categories"
                    R.id.nav_orders     -> "Orders"
                    R.id.nav_profile    -> "Profile"
                    else                -> "Unknown"
                }
                view.showNavigationMessage(label)
            }
        }
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Apply the active category filter and search query together,
     * then push the result to the View.
     *
     * This is the single place where both filters are composed, keeping
     * the logic DRY and easy to extend.
     */
    fun applyFilters() {
        val result = model.filterBySearch(currentSearchQuery, allProducts, activeCategoryId)
        view.showFilteredProducts(result)
    }
}
