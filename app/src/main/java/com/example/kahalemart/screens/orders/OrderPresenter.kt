package com.example.kahalemart.screens.orders
import com.example.kahalemart.data.models.Order
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper
class OrderPresenter(val view: OrderContract.View) : OrderContract.Presenter {
    val model = OrderModel()
    override fun loadOrders() {
        val orders = model.getOrders()
        if (orders.isEmpty()) {
            view.showEmptyState()
        } else {
            view.showOrderHistory(orders)
        }
    }
    override fun onViewDetailsClicked(order: Order, position: Int) {
        view.showMessage("${order.orderNumber} - ${order.status}")
    }
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.ORDERS
        )
    }
}
