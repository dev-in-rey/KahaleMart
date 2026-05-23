package com.example.kahalemart.screens.dashboard

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Category
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.screens.cart.CartActivity
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Dashboard Activity - View Layer (Home Screen)
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Responsibilities:
 * - Render the home screen (search, categories, promo banner, product grid, bottom nav)
 * - Capture user interactions and forward them to the Presenter
 * - Update UI based on Presenter instructions (no business logic here)
 *
 * Category filtering flow:
 *   User taps category → onCategorySelected(id) → Presenter filters → showFilteredProducts()
 *   → productGridAdapter.updateProducts() → RecyclerView refreshes
 */
class DashboardActivity : AppCompatActivity(), DashboardContract.View {

    var presenter: DashboardPresenter? = null

    // UI components
    var edittextSearch: EditText? = null
    var recyclerviewCategories: RecyclerView? = null
    var recyclerviewProducts: RecyclerView? = null
    var bottomNavigation: BottomNavigationView? = null

    // Adapters
    var categoryAdapter: CategoryAdapter? = null
    var productGridAdapter: ProductGridAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        presenter = DashboardPresenter(this)

        setupViews()
        setupSearch()
        setupBottomNavigation()

        presenter?.loadData()
    }

    // -------------------------------------------------------------------------
    // Setup helpers
    // -------------------------------------------------------------------------

    fun setupViews() {
        edittextSearch = findViewById(R.id.edittextSearch)
        recyclerviewCategories = findViewById(R.id.recyclerviewCategories)
        recyclerviewProducts = findViewById(R.id.recyclerviewProducts)
        bottomNavigation = findViewById(R.id.bottomNavigation)

        // Horizontal linear layout for categories
        recyclerviewCategories?.layoutManager = LinearLayoutManager(
            this, LinearLayoutManager.HORIZONTAL, false
        )

        // 2-column grid for products
        recyclerviewProducts?.layoutManager = GridLayoutManager(this, 2)
    }

    fun setupSearch() {
        edittextSearch?.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                presenter?.onSearchInput(s.toString())
            }
        })
    }

    fun setupBottomNavigation() {
        bottomNavigation?.setOnItemSelectedListener { item ->
            presenter?.onNavigationItemSelected(item.itemId)
            true
        }
    }

    // -------------------------------------------------------------------------
    // DashboardContract.View implementation
    // -------------------------------------------------------------------------

    /**
     * VIEW LAYER: Populate the horizontal category RecyclerView.
     * Called once on initial load.
     */
    override fun displayCategories(categories: List<Category>) {
        categoryAdapter = CategoryAdapter(categories) { category ->
            // Forward the category id to the Presenter for filter logic
            presenter?.onCategorySelected(category.id)
        }
        recyclerviewCategories?.adapter = categoryAdapter
    }

    /**
     * VIEW LAYER: Populate the product grid on initial load.
     * Creates the adapter the first time; subsequent updates go through
     * showFilteredProducts() to keep the two paths distinct.
     */
    override fun displayProducts(products: List<Product>) {
        productGridAdapter = ProductGridAdapter(
            products,
            onProductClick = { product, position ->
                presenter?.onProductClicked(product, position)
            },
            onAddToCartClick = { product, position ->
                presenter?.onAddToCartClicked(product, position)
            }
        )
        recyclerviewProducts?.adapter = productGridAdapter
    }

    /**
     * VIEW LAYER: Update the product grid with a filtered list.
     * Called by the Presenter after every category or search change.
     * Uses DiffUtil-friendly updateProducts() on the adapter for smooth updates.
     */
    override fun showFilteredProducts(products: List<Product>) {
        productGridAdapter?.updateProducts(products)
    }

    /**
     * VIEW LAYER: Reflect the active category selection in the category row.
     * Delegates the visual change to the adapter so the Activity stays UI-only.
     *
     * @param selectedCategoryId The id of the active filter, or null to clear all
     */
    override fun updateSelectedCategoryUi(selectedCategoryId: String?) {
        categoryAdapter?.setSelectedCategory(selectedCategoryId)
    }

    override fun showProductClickMessage(message: String) {
        showToast(message)
    }

    override fun showAddToCartMessage(message: String) {
        showToast(message)
    }

    override fun showNavigationMessage(message: String) {
        showToast(message)
    }

    override fun showMessage(message: String) {
        showToast(message)
    }

    /**
     * VIEW LAYER: Navigate to the Cart screen via Intent.
     */
    override fun navigateToCart() {
        startActivity(Intent(this, CartActivity::class.java))
    }
}
