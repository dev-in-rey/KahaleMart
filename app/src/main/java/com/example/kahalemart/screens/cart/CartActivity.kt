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
import com.example.kahalemart.screens.orders.OrderActivity
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Cart Activity - View Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Implements NavigableView for centralized bottom navigation handling.
 */
class CartActivity : AppCompatActivity(), CartContract.View, NavigableView {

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

        presenter?.loadCart()
    }

    // -------------------------------------------------------------------------
    // Setup helpers
    // -------------------------------------------------------------------------

    fun setupViews() {
        linearlayoutCartContent = findViewById(R.id.linearlayoutCartContent)
        recyclerviewCartItems = findViewById(R.id.recyclerviewCartItems)
        textviewItemCountBadge = findViewById(R.id.textviewItemCountBadge)
        textviewSubtotal = findViewById(R.id.textviewSubtotal)
        textviewDeliveryFee = findViewById(R.id.textviewDeliveryFee)
        textviewTotal = findViewById(R.id.textviewTotal)
        buttonCheckout = findViewById(R.id.buttonCheckout)
        linearlayoutEmptyState = findViewById(R.id.linearlayoutEmptyState)
        buttonGoShopping = findViewById(R.id.buttonGoShopping)
        bottomNavigation = findViewById(R.id.bottomNavigation)

        recyclerviewCartItems?.layoutManager = LinearLayoutManager(this)
    }

    fun setupListeners() {
        findViewById<android.widget.ImageView>(R.id.imageviewBack)?.setOnClickListener {
            navigateTo(NavDestination.HOME)
        }

        buttonCheckout?.setOnClickListener {
            presenter?.onCheckoutClicked()
        }

        buttonGoShopping?.setOnClickListener {
            navigateTo(NavDestination.HOME)
        }
    }

    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_cart) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }

    /**
     * Re-sync the active tab and reload cart data when this Activity
     * comes back to the foreground. This ensures items added from the
     * Home screen are visible when the user navigates to Cart.
     */
    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_cart)
        presenter?.loadCart()
    }

    // -------------------------------------------------------------------------
    // NavigableView implementation (centralized navigation)
    // -------------------------------------------------------------------------

    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // -------------------------------------------------------------------------
    // CartContract.View implementation
    // -------------------------------------------------------------------------

    override fun showEmptyState() {
        linearlayoutCartContent?.visibility = View.GONE
        linearlayoutEmptyState?.visibility = View.VISIBLE
    }

    override fun showCartContent() {
        linearlayoutCartContent?.visibility = View.VISIBLE
        linearlayoutEmptyState?.visibility = View.GONE
    }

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

    override fun updateItemCountBadge(count: Int) {
        textviewItemCountBadge?.text = count.toString()
    }

    override fun updateOrderSummary(subtotal: String, deliveryFee: String, total: String) {
        textviewSubtotal?.text = subtotal
        textviewDeliveryFee?.text = deliveryFee
        textviewTotal?.text = total
    }

    override fun showMessage(message: String) {
        showToast(message)
    }

    /**
     * Navigate to Orders after checkout.
     * Does NOT finish CartActivity — when the user navigates back to Cart,
     * onResume → loadCart() will correctly show the empty state.
     */
    override fun navigateToOrdersAfterCheckout() {
        val intent = Intent(this, OrderActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        startActivity(intent)
        overridePendingTransition(0, 0)
    }
}
