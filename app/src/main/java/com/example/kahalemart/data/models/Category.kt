package com.example.kahalemart.data.models

/**
 * Category Data Model
 * Location: app/src/main/java/com/example/kahalemart/data/models/Category.kt
 *
 * Represents a product category in the KahaleMart app.
 *
 * @param id Unique identifier used for filtering (e.g., "fruits", "vegetables")
 * @param name Display name shown below the icon
 * @param iconResId Drawable resource for the category icon
 */
data class Category(
    val id: String,
    val name: String,
    val iconResId: Int
)
