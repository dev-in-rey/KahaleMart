package com.example.kahalemart.screens.cart

import com.example.kahalemart.data.models.CartItem

/**
 * Contract Interface for Cart Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartContract.kt
 *
 * Defines the communication contract between View and Presenter
 * following the MVP architecture pattern.
 *
 * The Cart screen supports:
 * - Displaying cart items with quantity controls
 * - Empty state when no items are in the cart
 * - Order summary calculation (subtotal, delivery fee, total)
 * - Item removal and quantity adjustment
 */
interface CartContract {

    /**
     * View Interface - Implemented by CartActivity
     * VIEW LAYER: Only UI-related methods, no business logic
     */
    interface View {
        // Show the empty cart state (hide cart content, show empty message)
        fun showEmptyState()

        // Show the cart content (hide empty state, show items + summary)
        fun showCartContent()

        // Display cart items in the RecyclerView
        fun showCartItems(items: List<CartItem>)

        // Update the item count badge in the header
        fun updateItemCountBadge(count: Int)

        // Update the order summary section (subtotal, delivery fee, total)
        fun updateOrderSummary(subtotal: String, deliveryFee: String, total: String)

        // Show a toast message (using reusable extension)
        fun showMessage(message: String)

        // Navigate back to the Dashboard/Home screen
        fun navigateToDashboard()
    }

    /**
     * Presenter Interface - Implemented by CartPresenter
     * PRESENTER LAYER: Business logic methods
     */
    interface Presenter {
        // Load cart data and determine if empty or populated
        fun loadCart()

        // Handle increase quantity button click
        fun onIncreaseQuantity(position: Int)

        // Handle decrease quantity button click
        fun onDecreaseQuantity(position: Int)

        // Handle delete/remove item button click
        fun onRemoveItem(position: Int)

        // Handle checkout button click
        fun onCheckoutClicked()

        // Handle bottom navigation item selection
        fun onNavigationItemSelected(itemId: Int)
    }
}
