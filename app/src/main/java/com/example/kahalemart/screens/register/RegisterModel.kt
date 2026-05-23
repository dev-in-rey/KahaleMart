package com.example.kahalemart.screens.register
import com.example.kahalemart.data.repository.UserRepository
class RegisterModel {
    fun register(
        email: String,
        password: String,
        fullName: String,
        phone: String
    ): Boolean {
        return UserRepository.register(
            email = email,
            password = password,
            fullName = fullName,
            phone = phone
        )
    }
}
