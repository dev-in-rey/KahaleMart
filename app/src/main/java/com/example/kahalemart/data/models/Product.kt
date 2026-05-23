package com.example.kahalemart.data.models

/**
 * Product Data Model
 * Location: app/src/main/java/com/example/kahalemart/data/models/Product.kt
 *
 * @param name Display name of the product
 * @param price Formatted price string (e.g., "₱4.99")
 * @param unit Sizing/unit label (e.g., "per pack", "per lb")
 * @param categoryId Maps to a Category.id for filtering
 * @param imageUri URI string of the product image (from gallery), empty if no image
 */
data class Product(
    val name: String,
    val price: String,
    val unit: String = "",
    val categoryId: String = "",
    val imageUri: String = ""
)
