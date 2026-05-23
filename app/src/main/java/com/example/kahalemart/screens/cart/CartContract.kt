package com.example.kahalemart.screens.cart

import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.utils.NavDestination

/**
 * Contract Interface for Cart Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartContract.kt
 *
 * Navigation is handled via NavigableView (navigateTo) for bottom nav,
 * plus a special navigateToOrdersAfterCheckout for the checkout flow.
 */
interface CartContract {

    interface View {
        fun showEmptyState()
        fun showCartContent()
        fun showCartItems(items: List<CartItem>)
        fun updateItemCountBadge(count: Int)
        fun updateOrderSummary(subtotal: String, deliveryFee: String, total: String)
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)
        fun navigateToOrdersAfterCheckout()
    }

    interface Presenter {
        fun loadCart()
        fun onIncreaseQuantity(position: Int)
        fun onDecreaseQuantity(position: Int)
        fun onRemoveItem(position: Int)
        fun onCheckoutClicked()
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
