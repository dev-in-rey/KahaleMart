package com.example.kahalemart.screens.profile
import com.example.kahalemart.data.repository.CartRepository
import com.example.kahalemart.data.repository.OrderRepository
import com.example.kahalemart.data.repository.SessionRepository
class ProfileModel {
    fun getUserName(): String = SessionRepository.currentUserName
    fun getUserEmail(): String = SessionRepository.currentUserEmail
    fun getUserPhone(): String = SessionRepository.currentUserPhone
    fun getOrdersCount(): Int = OrderRepository.getOrders().size
    fun getFavoritesCount(): Int = 8
    fun getTotalSpent(): Double {
        return OrderRepository.getOrders().sumOf { order ->
            order.totalPrice
                .replace("$", "")
                .replace("₱", "")
                .toDoubleOrNull() ?: 0.0
        }
    }
    fun logout() {
        SessionRepository.clearSession()
        CartRepository.clearCart()
    }
}
