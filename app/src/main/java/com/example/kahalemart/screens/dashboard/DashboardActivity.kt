package com.example.kahalemart.screens.dashboard

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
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
 * Displays search bar, promo banner, and product grid.
 * Categories section has been removed.
 */
class DashboardActivity : AppCompatActivity(), DashboardContract.View, NavigableView {

    var presenter: DashboardPresenter? = null

    var edittextSearch: EditText? = null
    var recyclerviewProducts: RecyclerView? = null
    var bottomNavigation: BottomNavigationView? = null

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

    fun setupViews() {
        edittextSearch = findViewById(R.id.edittextSearch)
        recyclerviewProducts = findViewById(R.id.recyclerviewProducts)
        bottomNavigation = findViewById(R.id.bottomNavigation)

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

    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_home)
        presenter?.refreshProducts()
    }

    // NavigableView
    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // DashboardContract.View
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
