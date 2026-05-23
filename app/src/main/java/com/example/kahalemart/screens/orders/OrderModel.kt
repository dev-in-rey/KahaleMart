package com.example.kahalemart.screens.orders
import com.example.kahalemart.data.models.Order
import com.example.kahalemart.data.repository.OrderRepository
class OrderModel {
    fun getOrders(): List<Order> {
        return OrderRepository.getOrders()
    }
    fun isEmpty(): Boolean {
        return OrderRepository.isEmpty()
    }
}
