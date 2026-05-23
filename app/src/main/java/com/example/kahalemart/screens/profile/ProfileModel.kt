package com.example.kahalemart.screens.profile

import com.example.kahalemart.data.repository.CartRepository
import com.example.kahalemart.data.repository.OrderRepository
import com.example.kahalemart.data.repository.SessionRepository

/**
 * Profile Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/profile/ProfileModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Acts as an interactor between the ProfilePresenter and the data repositories.
 * Fetches user info from SessionRepository and stats from OrderRepository.
 */
class ProfileModel {

    /**
     * Get the current user's display name.
     */
    fun getUserName(): String = SessionRepository.currentUserName

    /**
     * Get the current user's email.
     */
    fun getUserEmail(): String = SessionRepository.currentUserEmail

    /**
     * Get the current user's phone number.
     */
    fun getUserPhone(): String = SessionRepository.currentUserPhone

    /**
     * Get the total number of orders placed.
     */
    fun getOrdersCount(): Int = OrderRepository.getOrders().size

    /**
     * Get the favorites count (mock value for now).
     */
    fun getFavoritesCount(): Int = 8

    /**
     * Calculate the total amount spent across all orders.
     * Parses the totalPrice string from each order.
     */
    fun getTotalSpent(): Double {
        return OrderRepository.getOrders().sumOf { order ->
            order.totalPrice
                .replace("$", "")
                .replace("₱", "")
                .toDoubleOrNull() ?: 0.0
        }
    }

    /**
     * Perform logout: clear session and cart data.
     */
    fun logout() {
        SessionRepository.clearSession()
        CartRepository.clearCart()
    }
}
