package com.example.kahalemart.data.models

/**
 * Cart Item Data Model
 * Location: app/src/main/java/com/example/kahalemart/data/models/CartItem.kt
 *
 * Represents a product in the shopping cart with its quantity.
 *
 * @param product The product added to the cart
 * @param quantity Number of units of this product in the cart
 */
data class CartItem(
    val product: Product,
    var quantity: Int = 1
)
