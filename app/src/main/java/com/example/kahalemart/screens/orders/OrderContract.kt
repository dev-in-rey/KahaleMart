package com.example.kahalemart.screens.orders

import com.example.kahalemart.data.models.Order
import com.example.kahalemart.utils.NavDestination

/**
 * Contract Interface for Orders Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/orders/OrderContract.kt
 *
 * Navigation is handled via NavigableView (navigateTo) for bottom nav.
 */
interface OrderContract {

    interface View {
        fun showEmptyState()
        fun showOrderHistory(orders: List<Order>)
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)
    }

    interface Presenter {
        fun loadOrders()
        fun onViewDetailsClicked(order: Order, position: Int)
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
