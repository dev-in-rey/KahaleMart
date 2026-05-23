package com.example.kahalemart.screens.cart

import com.example.kahalemart.R

/**
 * Cart Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartPresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 * Handles all business logic for the cart screen:
 * - Determining empty vs populated state
 * - Calculating order totals
 * - Adjusting item quantities
 * - Removing items
 * - Navigation handling
 */
class CartPresenter(val view: CartContract.View) : CartContract.Presenter {

    val model = CartModel()

    /**
     * Load cart data from the Model.
     * Evaluates whether the cart is empty and shows the appropriate state.
     * If populated, displays items and calculates the order summary.
     */
    override fun loadCart() {
        if (model.isCartEmpty()) {
            view.showEmptyState()
        } else {
            view.showCartContent()
            refreshCartDisplay()
        }
    }

    /**
     * Handle increase quantity button click.
     * Increments the quantity of the item at the given position,
     * then refreshes the entire cart display.
     *
     * @param position Index of the item in the cart list
     */
    override fun onIncreaseQuantity(position: Int) {
        model.increaseQuantity(position)
        refreshCartDisplay()
    }

    /**
     * Handle decrease quantity button click.
     * Decrements the quantity (removes item if it reaches 0).
     * Checks if the cart becomes empty after the operation.
     *
     * @param position Index of the item in the cart list
     */
    override fun onDecreaseQuantity(position: Int) {
        model.decreaseQuantity(position)
        checkEmptyAndRefresh()
    }

    /**
     * Handle delete/remove item button click.
     * Removes the item entirely from the cart.
     * Checks if the cart becomes empty after the operation.
     *
     * @param position Index of the item to remove
     */
    override fun onRemoveItem(position: Int) {
        model.removeItem(position)
        view.showMessage("Item removed from cart")
        checkEmptyAndRefresh()
    }

    /**
     * Handle checkout button click.
     * In a real app this would navigate to a checkout flow.
     */
    override fun onCheckoutClicked() {
        view.showMessage("Proceeding to checkout...")
    }

    /**
     * Handle bottom navigation item selection.
     *
     * @param itemId The menu item ID that was selected
     */
    override fun onNavigationItemSelected(itemId: Int) {
        when (itemId) {
            R.id.nav_home -> view.navigateToDashboard()
            R.id.nav_categories -> view.showMessage("Categories")
            R.id.nav_orders -> view.showMessage("Orders")
            R.id.nav_cart -> { /* Already on cart */ }
            R.id.nav_profile -> view.showMessage("Profile")
        }
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Refresh the cart items list, badge count, and order summary.
     */
    fun refreshCartDisplay() {
        val items = model.getCartItems()
        view.showCartItems(items)
        view.updateItemCountBadge(model.getTotalItemCount())
        updateSummary()
    }

    /**
     * Check if the cart is now empty after a removal/decrease.
     * If empty, switch to empty state. Otherwise refresh normally.
     */
    fun checkEmptyAndRefresh() {
        if (model.isCartEmpty()) {
            view.showEmptyState()
        } else {
            view.showCartContent()
            refreshCartDisplay()
        }
    }

    /**
     * Calculate and format the order summary values,
     * then push them to the View.
     */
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
