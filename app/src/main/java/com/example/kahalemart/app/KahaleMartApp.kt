package com.example.kahalemart.app

import android.app.Application
import android.util.Log
import com.example.kahalemart.data.models.Product

class KahaleMartApp : Application() {
    
    // Simple state variables
    private var loggedInUsername = ""
    private var shoppingCart = mutableListOf<Product>()
    
    override fun onCreate() {
        super.onCreate()
        Log.e("KahaleMartApp", "KahaleMartApp:onCreate() is called")
    }
    
    // User state methods
    fun getLoggedInUsername() = this.loggedInUsername
    
    fun setLoggedInUsername(username: String) {
        this.loggedInUsername = username
    }
    
    fun isUserLoggedIn() = this.loggedInUsername.isNotEmpty()
    
    fun logout() {
        this.loggedInUsername = ""
        this.shoppingCart.clear()
    }
    
    // Shopping cart methods
    fun getShoppingCart() = this.shoppingCart
    
    fun addToCart(product: Product) {
        this.shoppingCart.add(product)
        Log.e("KahaleMartApp", "Added to cart: ${product.name}")
    }
    
    fun removeFromCart(product: Product) {
        this.shoppingCart.remove(product)
        Log.e("KahaleMartApp", "Removed from cart: ${product.name}")
    }
    
    fun clearCart() {
        this.shoppingCart.clear()
        Log.e("KahaleMartApp", "Cart cleared")
    }
    
    fun getCartItemCount() = this.shoppingCart.size
    
    fun getCartTotal(): Double {
        var total = 0.0
        for (product in shoppingCart) {
            // Remove $ sign and convert to double
            val priceString = product.price.replace("$", "")
            total += priceString.toDoubleOrNull() ?: 0.0
        }
        return total
    }
}
