package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.Order
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Order Repository - Singleton in-memory order history store
 * Location: app/src/main/java/com/example/kahalemart/data/repository/OrderRepository.kt
 *
 * Manages order history globally so it persists across Activities.
 * Uses Kotlin object for singleton pattern.
 *
 * This is the single source of truth for all order data.
 * New orders are added at the top of the list (most recent first).
 */
object OrderRepository {

    // In-memory order storage (private to avoid JVM getter name clash)
    private val orders = mutableListOf<Order>()

    // Counter for generating sequential order numbers
    private var orderCounter = 0

    /**
     * Initialize with some sample historical orders.
     * Called once on first access.
     */
    init {
        orders.addAll(listOf(
            Order(
                orderNumber = "Order #KM-2024-001",
                date = "March 6, 2026",
                status = "Delivered",
                itemCount = 5,
                totalPrice = "$42.95"
            ),
            Order(
                orderNumber = "Order #KM-2024-002",
                date = "March 4, 2026",
                status = "Processing",
                itemCount = 3,
                totalPrice = "$28.47"
            ),
            Order(
                orderNumber = "Order #KM-2024-003",
                date = "March 1, 2026",
                status = "Delivered",
                itemCount = 8,
                totalPrice = "$67.92"
            ),
            Order(
                orderNumber = "Order #KM-2024-004",
                date = "February 28, 2026",
                status = "Cancelled",
                itemCount = 2,
                totalPrice = "$15.98"
            )
        ))
        orderCounter = orders.size
    }

    /**
     * Get all orders (most recent first).
     *
     * @return Copy of the order list
     */
    fun getOrders(): List<Order> = orders.toList()

    /**
     * Place a new order.
     * Generates a sequential order number and the current date.
     * The new order is inserted at the top of the list.
     * Status is set to "Processing" for newly placed orders.
     *
     * @param itemCount Total number of items in the order
     * @param totalPrice Formatted total price string (e.g., "$29.93")
     * @return The newly created Order
     */
    fun placeOrder(itemCount: Int, totalPrice: String): Order {
        orderCounter++
        val orderNumber = "Order #KM-2024-" + String.format("%03d", orderCounter)
        val currentDate = SimpleDateFormat("MMMM d, yyyy", Locale.getDefault()).format(Date())

        val newOrder = Order(
            orderNumber = orderNumber,
            date = currentDate,
            status = "Processing",
            itemCount = itemCount,
            totalPrice = totalPrice
        )

        // Insert at the top (most recent first)
        orders.add(0, newOrder)
        return newOrder
    }

    /**
     * Check if there are any orders.
     */
    fun isEmpty(): Boolean = orders.isEmpty()
}
