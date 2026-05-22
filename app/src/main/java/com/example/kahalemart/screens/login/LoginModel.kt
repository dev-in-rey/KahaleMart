package com.example.kahalemart.screens.login

import com.example.kahalemart.data.repository.UserRepository

class LoginModel {

    fun login(email: String, password: String): Boolean {
        return UserRepository.login(email, password)
    }
}
