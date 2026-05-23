package com.example.kahalemart.screens.dashboard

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
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Dashboard Activity - View Layer (Home Screen)
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Implements NavigableView for centralized bottom navigation handling.
 */
class DashboardActivity : AppCompatActivity(), DashboardContract.View, NavigableView {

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

        recyclerviewCategories?.layoutManager = LinearLayoutManager(
            this, LinearLayoutManager.HORIZONTAL, false
        )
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
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_home) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }

    /**
     * Re-sync the active tab when this Activity comes back to the foreground.
     * Also refresh products to pick up any new items added by the Seller.
     */
    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_home)
        presenter?.refreshProducts()
    }

    // -------------------------------------------------------------------------
    // NavigableView implementation (centralized navigation)
    // -------------------------------------------------------------------------

    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // -------------------------------------------------------------------------
    // DashboardContract.View implementation
    // -------------------------------------------------------------------------

    override fun displayCategories(categories: List<Category>) {
        categoryAdapter = CategoryAdapter(categories) { category ->
            presenter?.onCategorySelected(category.id)
        }
        recyclerviewCategories?.adapter = categoryAdapter
    }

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

    override fun showFilteredProducts(products: List<Product>) {
        productGridAdapter?.updateProducts(products)
    }

    override fun updateSelectedCategoryUi(selectedCategoryId: String?) {
        categoryAdapter?.setSelectedCategory(selectedCategoryId)
    }

    override fun showProductClickMessage(message: String) {
        showToast(message)
    }

    override fun showAddToCartMessage(message: String) {
        showToast(message)
    }

    override fun showMessage(message: String) {
        showToast(message)
    }
}
