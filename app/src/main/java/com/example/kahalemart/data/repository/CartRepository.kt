package com.example.kahalemart.data.repository
import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.data.models.Product
object CartRepository {
    private val cartItems = mutableListOf<CartItem>()
    fun addToCart(product: Product) {
        val existingItem = cartItems.find { it.product.name == product.name }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(product, 1))
        }
    }
    fun removeItem(position: Int) {
        if (position in cartItems.indices) {
            cartItems.removeAt(position)
        }
    }
    fun increaseQuantity(position: Int) {
        if (position in cartItems.indices) {
            cartItems[position].quantity++
        }
    }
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
    fun getCartItems(): List<CartItem> = cartItems.toList()
    fun getTotalItemCount(): Int = cartItems.sumOf { it.quantity }
    fun getSubtotal(): Double {
        return cartItems.sumOf { item ->
            val priceValue = item.product.price
                .replace("$", "")
                .replace("₱", "")
                .toDoubleOrNull() ?: 0.0
            priceValue * item.quantity
        }
    }
    fun clearCart() {
        cartItems.clear()
    }
    fun isEmpty(): Boolean = cartItems.isEmpty()
}
