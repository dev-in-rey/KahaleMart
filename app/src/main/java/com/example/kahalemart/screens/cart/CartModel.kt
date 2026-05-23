package com.example.kahalemart.screens.cart

import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.data.repository.CartRepository

/**
 * Cart Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Acts as an interactor between the CartPresenter and the CartRepository.
 * Delegates all data operations to the singleton CartRepository.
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
}
