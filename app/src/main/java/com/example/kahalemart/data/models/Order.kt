package com.example.kahalemart.data.models

/**
 * Order Data Model
 * Location: app/src/main/java/com/example/kahalemart/data/models/Order.kt
 *
 * Represents a past order in the KahaleMart app.
 *
 * @param orderNumber Unique order identifier (e.g., "#KM-2024-001")
 * @param date Human-readable date string (e.g., "March 6, 2026")
 * @param status Order status: "Delivered", "Processing", or "Cancelled"
 * @param itemCount Total number of items in the order
 * @param totalPrice Formatted total price string (e.g., "$42.95")
 */
data class Order(
    val orderNumber: String,
    val date: String,
    val status: String,
    val itemCount: Int,
    val totalPrice: String
)
