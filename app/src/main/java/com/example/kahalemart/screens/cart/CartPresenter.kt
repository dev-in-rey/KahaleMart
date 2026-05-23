package com.example.kahalemart.screens.cart

import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper

/**
 * Cart Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartPresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 * Uses NavigationPresenterHelper for centralized navigation logic.
 * No Android framework dependencies.
 */
class CartPresenter(val view: CartContract.View) : CartContract.Presenter {

    val model = CartModel()

    override fun loadCart() {
        if (model.isCartEmpty()) {
            view.showEmptyState()
        } else {
            view.showCartContent()
            refreshCartDisplay()
        }
    }

    override fun onIncreaseQuantity(position: Int) {
        model.increaseQuantity(position)
        refreshCartDisplay()
    }

    override fun onDecreaseQuantity(position: Int) {
        model.decreaseQuantity(position)
        checkEmptyAndRefresh()
    }

    override fun onRemoveItem(position: Int) {
        model.removeItem(position)
        view.showMessage("Item removed from cart")
        checkEmptyAndRefresh()
    }

    /**
     * Checkout flow:
     * 1. Validate cart is not empty
     * 2. Create order via Model (clears cart internally)
     * 3. Show success message
     * 4. Navigate to Orders (special method that finishes Cart)
     */
    override fun onCheckoutClicked() {
        if (model.isCartEmpty()) {
            view.showMessage("Your cart is empty")
            return
        }

        val newOrder = model.checkout()
        view.showMessage("Order placed: ${newOrder.orderNumber}")
        view.navigateToOrdersAfterCheckout()
    }

    /**
     * Handle bottom navigation selection.
     * Delegates to NavigationPresenterHelper for DRY logic.
     */
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.CART
        )
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    fun refreshCartDisplay() {
        val items = model.getCartItems()
        view.showCartItems(items)
        view.updateItemCountBadge(model.getTotalItemCount())
        updateSummary()
    }

    fun checkEmptyAndRefresh() {
        if (model.isCartEmpty()) {
            view.showEmptyState()
        } else {
            view.showCartContent()
            refreshCartDisplay()
        }
    }

    fun updateSummary() {
        val subtotal = model.getSubtotal()
        val deliveryFee = model.deliveryFee
        val total = model.getTotal()

        val formattedSubtotal = "$" + String.format("%.2f", subtotal)
        val formattedDelivery = "$" + String.format("%.2f", deliveryFee)
        val formattedTotal = "$" + String.format("%.2f", total)

        view.updateOrderSummary(
            subtotal = formattedSubtotal,
            deliveryFee = formattedDelivery,
            total = formattedTotal
        )
    }
}
