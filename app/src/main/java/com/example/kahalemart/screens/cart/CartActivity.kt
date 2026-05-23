package com.example.kahalemart.screens.cart

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.screens.dashboard.DashboardActivity
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Cart Activity - View Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Responsibilities:
 * - Display cart items or empty state
 * - Capture user interactions (quantity +/-, delete, checkout, navigation)
 * - Forward all actions to the Presenter
 * - Update UI based on Presenter instructions
 *
 * NO BUSINESS LOGIC HERE - all logic handled by CartPresenter.
 */
class CartActivity : AppCompatActivity(), CartContract.View {

    var presenter: CartPresenter? = null

    // UI Components - Cart Content
    var linearlayoutCartContent: LinearLayout? = null
    var recyclerviewCartItems: RecyclerView? = null
    var textviewItemCountBadge: TextView? = null
    var textviewSubtotal: TextView? = null
    var textviewDeliveryFee: TextView? = null
    var textviewTotal: TextView? = null
    var buttonCheckout: Button? = null

    // UI Components - Empty State
    var linearlayoutEmptyState: LinearLayout? = null
    var buttonGoShopping: Button? = null

    // Bottom Navigation
    var bottomNavigation: BottomNavigationView? = null

    // Adapter
    var cartItemAdapter: CartItemAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        presenter = CartPresenter(this)

        setupViews()
        setupListeners()
        setupBottomNavigation()

        // Load cart data - Presenter decides empty vs populated state
        presenter?.loadCart()
    }

    // -------------------------------------------------------------------------
    // Setup helpers
    // -------------------------------------------------------------------------

    fun setupViews() {
        // Cart content views
        linearlayoutCartContent = findViewById(R.id.linearlayoutCartContent)
        recyclerviewCartItems = findViewById(R.id.recyclerviewCartItems)
        textviewItemCountBadge = findViewById(R.id.textviewItemCountBadge)
        textviewSubtotal = findViewById(R.id.textviewSubtotal)
        textviewDeliveryFee = findViewById(R.id.textviewDeliveryFee)
        textviewTotal = findViewById(R.id.textviewTotal)
        buttonCheckout = findViewById(R.id.buttonCheckout)

        // Empty state views
        linearlayoutEmptyState = findViewById(R.id.linearlayoutEmptyState)
        buttonGoShopping = findViewById(R.id.buttonGoShopping)

        // Bottom navigation
        bottomNavigation = findViewById(R.id.bottomNavigation)

        // Setup RecyclerView with vertical linear layout
        recyclerviewCartItems?.layoutManager = LinearLayoutManager(this)
    }

    fun setupListeners() {
        // Back arrow - navigate back to dashboard
        findViewById<android.widget.ImageView>(R.id.imageviewBack)?.setOnClickListener {
            navigateToDashboard()
        }

        // Checkout button
        buttonCheckout?.setOnClickListener {
            presenter?.onCheckoutClicked()
        }

        // Go Shopping button (empty state)
        buttonGoShopping?.setOnClickListener {
            navigateToDashboard()
        }
    }

    fun setupBottomNavigation() {
        // Set Cart as the selected item
        bottomNavigation?.selectedItemId = R.id.nav_cart

        bottomNavigation?.setOnItemSelectedListener { item ->
            presenter?.onNavigationItemSelected(item.itemId)
            true
        }
    }

    // -------------------------------------------------------------------------
    // CartContract.View implementation
    // -------------------------------------------------------------------------

    /**
     * VIEW LAYER: Show the empty cart state.
     * Hides the cart content and shows the empty message + Go Shopping button.
     */
    override fun showEmptyState() {
        linearlayoutCartContent?.visibility = View.GONE
        linearlayoutEmptyState?.visibility = View.VISIBLE
    }

    /**
     * VIEW LAYER: Show the cart content.
     * Hides the empty state and shows items + summary.
     */
    override fun showCartContent() {
        linearlayoutCartContent?.visibility = View.VISIBLE
        linearlayoutEmptyState?.visibility = View.GONE
    }

    /**
     * VIEW LAYER: Display cart items in the RecyclerView.
     * Creates the adapter on first call, updates data on subsequent calls.
     *
     * @param items List of cart items to display
     */
    override fun showCartItems(items: List<CartItem>) {
        if (cartItemAdapter == null) {
            cartItemAdapter = CartItemAdapter(
                items,
                onIncreaseClick = { position -> presenter?.onIncreaseQuantity(position) },
                onDecreaseClick = { position -> presenter?.onDecreaseQuantity(position) },
                onDeleteClick = { position -> presenter?.onRemoveItem(position) }
            )
            recyclerviewCartItems?.adapter = cartItemAdapter
        } else {
            cartItemAdapter?.updateItems(items)
        }
    }

    /**
     * VIEW LAYER: Update the item count badge in the header.
     *
     * @param count Total number of items (sum of quantities)
     */
    override fun updateItemCountBadge(count: Int) {
        textviewItemCountBadge?.text = count.toString()
    }

    /**
     * VIEW LAYER: Update the order summary section.
     *
     * @param subtotal Formatted subtotal string (e.g., "$24.94")
     * @param deliveryFee Formatted delivery fee string (e.g., "$4.99")
     * @param total Formatted total string (e.g., "$29.93")
     */
    override fun updateOrderSummary(subtotal: String, deliveryFee: String, total: String) {
        textviewSubtotal?.text = subtotal
        textviewDeliveryFee?.text = deliveryFee
        textviewTotal?.text = total
    }

    /**
     * VIEW LAYER: Show a toast message using reusable extension.
     */
    override fun showMessage(message: String) {
        showToast(message)
    }

    /**
     * VIEW LAYER: Navigate back to the Dashboard screen.
     */
    override fun navigateToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }
}
