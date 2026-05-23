package com.example.kahalemart.data.models
data class Product(
    val name: String,
    val price: String,
    val unit: String = "",
    val categoryId: String = "",
    val imageUri: String = ""
)
