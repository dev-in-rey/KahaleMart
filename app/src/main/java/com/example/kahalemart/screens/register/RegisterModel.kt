package com.example.kahalemart.screens.register

import com.example.kahalemart.data.repository.UserRepository

class RegisterModel {
    fun register(username: String, pass: String): Boolean {
        return UserRepository.register(username, pass)
    }
}
