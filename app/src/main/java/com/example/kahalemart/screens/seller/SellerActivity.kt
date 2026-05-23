package com.example.kahalemart.screens.seller

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Seller Activity - View Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Implements NavigableView for centralized bottom navigation.
 */
class SellerActivity : AppCompatActivity(), SellerContract.View, NavigableView {

    var presenter: SellerPresenter? = null

    // UI Components
    var edittextProductName: EditText? = null
    var edittextProductPrice: EditText? = null
    var edittextProductQuantity: EditText? = null
    var buttonAddProduct: Button? = null
    var recyclerviewInventory: RecyclerView? = null
    var bottomNavigation: BottomNavigationView? = null

    // Adapter
    var inventoryAdapter: SellerInventoryAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seller)

        presenter = SellerPresenter(this)

        setupViews()
        setupListeners()
        setupBottomNavigation()

        presenter?.loadInventory()
    }

    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_seller)
    }

    // -------------------------------------------------------------------------
    // Setup helpers
    // -------------------------------------------------------------------------

    fun setupViews() {
        edittextProductName = findViewById(R.id.edittextProductName)
        edittextProductPrice = findViewById(R.id.edittextProductPrice)
        edittextProductQuantity = findViewById(R.id.edittextProductQuantity)
        buttonAddProduct = findViewById(R.id.buttonAddProduct)
        recyclerviewInventory = findViewById(R.id.recyclerviewInventory)
        bottomNavigation = findViewById(R.id.bottomNavigation)

        recyclerviewInventory?.layoutManager = LinearLayoutManager(this)
    }

    fun setupListeners() {
        buttonAddProduct?.setOnClickListener {
            presenter?.onAddProductClicked(
                edittextProductName?.text.toString(),
                edittextProductPrice?.text.toString(),
                edittextProductQuantity?.text.toString()
            )
        }
    }

    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_seller) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }

    // -------------------------------------------------------------------------
    // NavigableView implementation
    // -------------------------------------------------------------------------

    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // -------------------------------------------------------------------------
    // SellerContract.View implementation
    // -------------------------------------------------------------------------

    override fun showInventory(products: List<Product>) {
        if (inventoryAdapter == null) {
            inventoryAdapter = SellerInventoryAdapter(products)
            recyclerviewInventory?.adapter = inventoryAdapter
        } else {
            inventoryAdapter?.updateProducts(products)
        }
    }

    override fun clearInputFields() {
        edittextProductName?.text?.clear()
        edittextProductPrice?.text?.clear()
        edittextProductQuantity?.text?.clear()
        edittextProductName?.requestFocus()
    }

    override fun showMessage(message: String) {
        showToast(message)
    }
}
