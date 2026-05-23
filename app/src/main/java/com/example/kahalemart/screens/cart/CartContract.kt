package com.example.kahalemart.screens.cart
import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.utils.NavDestination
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
