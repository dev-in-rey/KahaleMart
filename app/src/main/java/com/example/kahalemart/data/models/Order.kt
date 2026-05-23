package com.example.kahalemart.data.models
data class Order(
    val orderNumber: String,
    val date: String,
    val status: String,
    val itemCount: Int,
    val totalPrice: String
)
