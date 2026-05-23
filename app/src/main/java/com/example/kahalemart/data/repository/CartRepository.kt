package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.data.models.Product

/**
 * Cart Repository - Singleton in-memory cart store
 * Location: app/src/main/java/com/example/kahalemart/data/repository/CartRepository.kt
 *
 * Manages the shopping cart state globally so it persists across Activities.
 * Uses Kotlin object for singleton pattern.
 */
object CartRepository {

    // In-memory cart storage (private to avoid JVM getter name clash)
    private val cartItems = mutableListOf<CartItem>()

    /**
     * Add a product to the cart.
     * If the product already exists, increment its quantity.
     *
     * @param product The product to add
     */
    fun addToCart(product: Product) {
        val existingItem = cartItems.find { it.product.name == product.name }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(product, 1))
        }
    }

    /**
     * Remove a cart item entirely by position.
     *
     * @param position Index of the item to remove
     */
    fun removeItem(position: Int) {
        if (position in cartItems.indices) {
            cartItems.removeAt(position)
        }
    }

    /**
     * Increase quantity of an item.
     *
     * @param position Index of the item
     */
    fun increaseQuantity(position: Int) {
        if (position in cartItems.indices) {
            cartItems[position].quantity++
        }
    }

    /**
     * Decrease quantity of an item.
     * Removes the item if quantity reaches 0.
     *
     * @param position Index of the item
     */
    fun decreaseQuantity(position: Int) {
        if (position in cartItems.indices) {
            val item = cartItems[position]
            if (item.quantity > 1) {
                item.quantity--
            } else {
                cartItems.removeAt(position)
            }
        }
    }

    /**
     * Get all cart items as a copy.
     */
    fun getCartItems(): List<CartItem> = cartItems.toList()

    /**
     * Get total number of individual items (sum of quantities).
     */
    fun getTotalItemCount(): Int = cartItems.sumOf { it.quantity }

    /**
     * Calculate the subtotal (sum of price * quantity for each item).
     */
    fun getSubtotal(): Double {
        return cartItems.sumOf { item ->
            val priceValue = item.product.price
                .replace("$", "")
                .replace("₱", "")
                .toDoubleOrNull() ?: 0.0
            priceValue * item.quantity
        }
    }

    /**
     * Clear the entire cart.
     */
    fun clearCart() {
        cartItems.clear()
    }

    /**
     * Check if the cart is empty.
     */
    fun isEmpty(): Boolean = cartItems.isEmpty()
}
