package com.example.kahalemart.screens.orders

import com.example.kahalemart.data.models.Order
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper

/**
 * Order Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/orders/OrderPresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 * Uses NavigationPresenterHelper for centralized navigation logic.
 * No Android framework dependencies.
 */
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

    /**
     * Handle bottom navigation selection.
     * Delegates to NavigationPresenterHelper for DRY logic.
     */
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.ORDERS
        )
    }
}
