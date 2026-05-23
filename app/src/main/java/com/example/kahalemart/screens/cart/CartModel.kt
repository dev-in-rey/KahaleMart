package com.example.kahalemart.screens.cart
import com.example.kahalemart.data.models.CartItem
import com.example.kahalemart.data.models.Order
import com.example.kahalemart.data.repository.CartRepository
import com.example.kahalemart.data.repository.OrderRepository
class CartModel {
    val deliveryFee: Double = 4.99
    fun getCartItems(): List<CartItem> = CartRepository.getCartItems()
    fun isCartEmpty(): Boolean = CartRepository.isEmpty()
    fun getTotalItemCount(): Int = CartRepository.getTotalItemCount()
    fun getSubtotal(): Double = CartRepository.getSubtotal()
    fun getTotal(): Double = getSubtotal() + deliveryFee
    fun increaseQuantity(position: Int) {
        CartRepository.increaseQuantity(position)
    }
    fun decreaseQuantity(position: Int) {
        CartRepository.decreaseQuantity(position)
    }
    fun removeItem(position: Int) {
        CartRepository.removeItem(position)
    }
    fun checkout(): Order {
        val itemCount = getTotalItemCount()
        val total = getTotal()
        val formattedTotal = "₱" + String.format("%.2f", total)
        val newOrder = OrderRepository.placeOrder(itemCount, formattedTotal)
        CartRepository.clearCart()
        return newOrder
    }
}
