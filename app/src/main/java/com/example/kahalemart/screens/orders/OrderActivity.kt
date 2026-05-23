package com.example.kahalemart.screens.orders

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Order
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Order Activity - View Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/orders/OrderActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Implements NavigableView for centralized bottom navigation handling.
 */
class OrderActivity : AppCompatActivity(), OrderContract.View, NavigableView {

    var presenter: OrderPresenter? = null

    // UI Components - Orders Content
    var linearlayoutOrdersContent: LinearLayout? = null
    var recyclerviewOrders: RecyclerView? = null

    // UI Components - Empty State
    var linearlayoutEmptyState: LinearLayout? = null
    var buttonStartShopping: Button? = null

    // Bottom Navigation
    var bottomNavigation: BottomNavigationView? = null

    // Adapter
    var orderItemAdapter: OrderItemAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders)

        presenter = OrderPresenter(this)

        setupViews()
        setupListeners()
        setupBottomNavigation()

        presenter?.loadOrders()
    }

    // -------------------------------------------------------------------------
    // Setup helpers
    // -------------------------------------------------------------------------

    fun setupViews() {
        linearlayoutOrdersContent = findViewById(R.id.linearlayoutOrdersContent)
        recyclerviewOrders = findViewById(R.id.recyclerviewOrders)
        linearlayoutEmptyState = findViewById(R.id.linearlayoutEmptyState)
        buttonStartShopping = findViewById(R.id.buttonStartShopping)
        bottomNavigation = findViewById(R.id.bottomNavigation)

        recyclerviewOrders?.layoutManager = LinearLayoutManager(this)
    }

    fun setupListeners() {
        buttonStartShopping?.setOnClickListener {
            navigateTo(NavDestination.HOME)
        }
    }

    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_orders) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }

    /**
     * Re-sync the active tab and reload order data when this Activity
     * comes back to the foreground. This ensures newly placed orders
     * (from checkout) are visible immediately.
     */
    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_orders)
        presenter?.loadOrders()
    }

    // -------------------------------------------------------------------------
    // NavigableView implementation (centralized navigation)
    // -------------------------------------------------------------------------

    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // -------------------------------------------------------------------------
    // OrderContract.View implementation
    // -------------------------------------------------------------------------

    override fun showEmptyState() {
        linearlayoutOrdersContent?.visibility = View.GONE
        linearlayoutEmptyState?.visibility = View.VISIBLE
    }

    override fun showOrderHistory(orders: List<Order>) {
        linearlayoutOrdersContent?.visibility = View.VISIBLE
        linearlayoutEmptyState?.visibility = View.GONE

        orderItemAdapter = OrderItemAdapter(orders) { order, position ->
            presenter?.onViewDetailsClicked(order, position)
        }
        recyclerviewOrders?.adapter = orderItemAdapter
    }

    override fun showMessage(message: String) {
        showToast(message)
    }
}
