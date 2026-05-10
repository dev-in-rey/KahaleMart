package com.example.kahalemart.screens.login

import com.example.kahalemart.data.repository.UserRepository

class LoginModel {
    fun login(username: String, pass: String): Boolean {
        return UserRepository.login(username, pass)
    }
}
