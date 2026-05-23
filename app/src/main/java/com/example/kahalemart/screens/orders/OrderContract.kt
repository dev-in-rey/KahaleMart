package com.example.kahalemart.screens.orders
import com.example.kahalemart.data.models.Order
import com.example.kahalemart.utils.NavDestination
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
