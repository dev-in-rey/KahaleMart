package com.example.kahalemart.screens.cart

import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.data.models.Order
import com.example.kahalemart.data.repository.CartRepository
import com.example.kahalemart.data.repository.OrderRepository

/**
 * Cart Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Acts as an interactor between the CartPresenter and the data repositories.
 * Handles both cart operations (CartRepository) and checkout (OrderRepository).
 */
class CartModel {

    // Fixed delivery fee
    val deliveryFee: Double = 4.99

    /**
     * Get all items currently in the cart.
     */
    fun getCartItems(): List<CartItem> = CartRepository.getCartItems()

    /**
     * Check if the cart is empty.
     */
    fun isCartEmpty(): Boolean = CartRepository.isEmpty()

    /**
     * Get total item count (sum of all quantities).
     */
    fun getTotalItemCount(): Int = CartRepository.getTotalItemCount()

    /**
     * Get the subtotal (sum of price * quantity).
     */
    fun getSubtotal(): Double = CartRepository.getSubtotal()

    /**
     * Get the total (subtotal + delivery fee).
     */
    fun getTotal(): Double = getSubtotal() + deliveryFee

    /**
     * Increase quantity of an item at the given position.
     */
    fun increaseQuantity(position: Int) {
        CartRepository.increaseQuantity(position)
    }

    /**
     * Decrease quantity of an item at the given position.
     * Removes the item if quantity reaches 0.
     */
    fun decreaseQuantity(position: Int) {
        CartRepository.decreaseQuantity(position)
    }

    /**
     * Remove an item entirely from the cart.
     */
    fun removeItem(position: Int) {
        CartRepository.removeItem(position)
    }

    /**
     * Process checkout: create an order from the current cart contents,
     * save it to OrderRepository, then clear the cart.
     *
     * This method:
     * 1. Calculates the total item count and formatted total price
     * 2. Places a new order in OrderRepository (status = "Processing")
     * 3. Clears all items from CartRepository
     *
     * @return The newly created Order object
     */
    fun checkout(): Order {
        val itemCount = getTotalItemCount()
        val total = getTotal()
        val formattedTotal = "$" + String.format("%.2f", total)

        // Place the order in OrderRepository
        val newOrder = OrderRepository.placeOrder(itemCount, formattedTotal)

        // Clear the cart after successful order placement
        CartRepository.clearCart()

        return newOrder
    }
}
