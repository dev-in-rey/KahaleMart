package com.example.kahalemart.screens.register

import com.example.kahalemart.data.repository.UserRepository

class RegisterModel {
    fun register(email: String, password: String): Boolean {
        return UserRepository.register(email, password)
    }
}
