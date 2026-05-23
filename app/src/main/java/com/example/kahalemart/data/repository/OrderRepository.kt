package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.Order
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Order Repository - Singleton in-memory order history store
 * Location: app/src/main/java/com/example/kahalemart/data/repository/OrderRepository.kt
 */
object OrderRepository {

    private val orders = mutableListOf<Order>()
    private var orderCounter = 0

    init {
        orders.addAll(listOf(
            Order("Order #KM-2024-001", "March 6, 2026", "Delivered", 5, "₱42.95"),
            Order("Order #KM-2024-002", "March 4, 2026", "Processing", 3, "₱28.47"),
            Order("Order #KM-2024-003", "March 1, 2026", "Delivered", 8, "₱67.92"),
            Order("Order #KM-2024-004", "February 28, 2026", "Cancelled", 2, "₱15.98")
        ))
        orderCounter = orders.size
    }

    fun getOrders(): List<Order> = orders.toList()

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

        orders.add(0, newOrder)
        return newOrder
    }

    fun isEmpty(): Boolean = orders.isEmpty()
}
