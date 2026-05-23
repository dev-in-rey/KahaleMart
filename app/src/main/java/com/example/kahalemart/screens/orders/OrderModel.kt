package com.example.kahalemart.screens.orders

import com.example.kahalemart.data.models.Order
import com.example.kahalemart.data.repository.OrderRepository

/**
 * Order Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/orders/OrderModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Acts as an interactor between the OrderPresenter and the OrderRepository.
 * Fetches order history from the singleton OrderRepository.
 *
 * The OrderRepository is pre-populated with sample data and also receives
 * new orders when the user checks out from the Cart screen.
 */
class OrderModel {

    /**
     * Get all orders from the repository (most recent first).
     *
     * @return List of Order objects representing order history
     */
    fun getOrders(): List<Order> {
        return OrderRepository.getOrders()
    }

    /**
     * Check if there are any orders.
     */
    fun isEmpty(): Boolean {
        return OrderRepository.isEmpty()
    }
}
